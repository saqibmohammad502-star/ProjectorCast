package com.saqib.projectorcast

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val title = TextView(this).apply {
            text = "ProjectorCast"
            textSize = 28f
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "Connect / Disconnect"
            textSize = 22f
            setOnClickListener { openCastSettings() }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
            addView(title)
            addView(button)
        }

        setContentView(layout)
    }

    private fun openCastSettings() {
        try {
            startActivity(Intent(Settings.ACTION_CAST_SETTINGS))
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Upar se neeche swipe karke Smart View / Cast dabaiye",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
