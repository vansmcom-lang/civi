package com.c10camping

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private var sleeping = false
    private var demoTemp = 19.5
    private lateinit var status: TextView
    private lateinit var sleepButton: Button
    private val bg = Color.rgb(8, 16, 29)
    private val panel = Color.rgb(18, 31, 49)
    private val cyan = Color.rgb(56, 189, 248)
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg; window.navigationBarColor = bg
        val root = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setBackgroundColor(bg); setPadding(dp(20),dp(18),dp(20),dp(16)) }
        val scroll = ScrollView(this)
        val body = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL }
        scroll.addView(body)
        body.addView(label("C10  SMART CAMPING", 12, cyan, true))
        body.addView(label("智能露营自动化", 27, Color.WHITE, true))
        body.addView(label("V0.1 · 手机端交互测试版", 13, Color.LTGRAY))
        body.addView(space(18))
        val vehicle = card()
        vehicle.addView(label("车辆状态  ·  演示模式",16,Color.WHITE,true))
        status = label("模拟连接中  ·  未连接真实车辆",13,Color.rgb(251,191,36))
        vehicle.addView(status)
        val metrics = LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL }
        metrics.addView(metric("车内温度","19.5℃"), LinearLayout.LayoutParams(0,dp(90),1f))
        metrics.addView(metric("车外温度","4℃"), LinearLayout.LayoutParams(0,dp(90),1f))
        metrics.addView(metric("电池电量","模拟数据"), LinearLayout.LayoutParams(0,dp(90),1f))
        vehicle.addView(metrics); body.addView(vehicle)
        body.addView(space(14))
        val sleep = card()
        sleep.addView(label("睡眠模式",19,Color.WHITE,true))
        sleep.addView(label("按设定间隔执行通风任务；此版本仅演示界面，不会控制车辆。",13,Color.LTGRAY))
        sleepButton = Button(this).apply { text="启动睡眠模式"; setOnClickListener { sleeping=!sleeping; text=if(sleeping) "暂停睡眠模式" else "启动睡眠模式"; status.text=if(sleeping) "睡眠模式已开启 · 演示状态" else "睡眠模式已暂停 · 演示状态" } }
        sleep.addView(sleepButton); body.addView(sleep)
        body.addView(space(14))
        val auto = card()
        auto.addView(label("自动化场景",19,Color.WHITE,true))
        scene(auto,"低温自动制热","低于 18℃ → 目标 20℃ · 风量 2档")
        scene(auto,"温度偏高自动通风","高于 26℃ 且车外低至少 3℃")
        scene(auto,"夏季自动制冷","高于 28℃ → 目标 25℃")
        scene(auto,"睡眠定时换气","启动后等待 120 分钟 · 通风 15 分钟")
        body.addView(auto)
        body.addView(space(14))
        val settings=card()
        settings.addView(label("睡眠参数",19,Color.WHITE,true))
        settings.addView(label("目标温度：19℃    换气间隔：120分钟    通风时长：15分钟",13,Color.LTGRAY))
        settings.addView(label("提示：无 CO₂ 监测，定时通风不能作为空气安全保障。",12,Color.rgb(251,191,36)))
        body.addView(settings)
        body.addView(space(20))
        body.addView(label("当前版本为离线交互原型。真实车辆接口、云端登录及后台自动调度尚未接入。",12,Color.GRAY))
        root.addView(scroll, LinearLayout.LayoutParams(-1,0,1f))
        setContentView(root)
    }
    private fun card()=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(dp(15),dp(14),dp(15),dp(14)); setBackgroundColor(panel) }
    private fun label(s:String,size:Int,color:Int,bold:Boolean=false)=TextView(this).apply { text=s; textSize=size.toFloat(); setTextColor(color); if(bold) setTypeface(null,Typeface.BOLD); setPadding(0,dp(5),0,dp(5)) }
    private fun space(h:Int)=TextView(this).apply { height=dp(h) }
    private fun metric(name:String,value:String)=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(dp(8),dp(8),dp(4),dp(4)); addView(label(name,11,Color.LTGRAY)); addView(label(value,18,cyan,true)) }
    private fun scene(parent:LinearLayout,title:String,desc:String) {
        val row=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(0,dp(8),0,dp(8)) }
        row.addView(label(title,15,Color.WHITE,true)); row.addView(label(desc,12,Color.LTGRAY))
        val toggle=Switch(this).apply { text="启用场景（演示）"; setTextColor(Color.LTGRAY) }
        row.addView(toggle); parent.addView(row)
    }
}
