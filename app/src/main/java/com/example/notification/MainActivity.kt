package com.example.notification

import android.R.attr.description
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.graphics.red

class MainActivity : AppCompatActivity() {
 val channelId = "chnnelId"
    val channelname = "chnnelName"
    val notificationid: Int = 1

    @SuppressLint("MissingPermission")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(this , 0,intent, PendingIntent.FLAG_MUTABLE)


        creatingnotification()
        val notifincation = NotificationCompat.Builder(this,channelId)
            .setSmallIcon(R.drawable.baseline_circle_notifications_24)
            .setContentTitle("show my notification")
            .setContentText("congratution my first notification on my app . woow good")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .build()



        val notificationManager = NotificationManagerCompat.from(this)
        val btn = findViewById<Button>(R.id.button)
        btn.setOnClickListener {
            notificationManager.notify(notificationid,notifincation)
        }


    }
    fun creatingnotification(){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val chennal = NotificationChannel(channelId, channelname, NotificationManager.IMPORTANCE_DEFAULT)
                  chennal.description="nothing show"


            val Manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            Manager.createNotificationChannel(chennal)
        }
    }


}