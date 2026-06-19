package com.thetilda.passwordgenerator

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private val lower = "abcdefghijklmnopqrstuvwxyz"
    private val upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    private val digits = "0123456789"
    private val specials = "!@#\$%^&*"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lengthInput = findViewById<EditText>(R.id.lengthInput)
        val countInput = findViewById<EditText>(R.id.countInput)
        val lowerBox = findViewById<CheckBox>(R.id.lowerBox)
        val upperBox = findViewById<CheckBox>(R.id.upperBox)
        val digitsBox = findViewById<CheckBox>(R.id.digitsBox)
        val specialsBox = findViewById<CheckBox>(R.id.specialsBox)
        val genBtn = findViewById<Button>(R.id.genBtn)
        val resultView = findViewById<TextView>(R.id.resultView)

        genBtn.setOnClickListener {
            val length = lengthInput.text.toString().trim().toIntOrNull()
            if (length == null || length !in 6..20) {
                toast("Длина пароля: от 6 до 20")
                return@setOnClickListener
            }

            val count = countInput.text.toString().trim().toIntOrNull()
            if (count == null || count !in 1..15) {
                toast("Количество паролей: от 1 до 15")
                return@setOnClickListener
            }

            val pool = StringBuilder()
            if (lowerBox.isChecked) pool.append(lower)
            if (upperBox.isChecked) pool.append(upper)
            if (digitsBox.isChecked) pool.append(digits)
            if (specialsBox.isChecked) pool.append(specials)

            if (pool.isEmpty()) {
                toast("Выберите хотя бы один тип символов")
                return@setOnClickListener
            }

            val passwords = (1..count).map { generate(length, pool.toString()) }
            resultView.text = passwords.joinToString("\n")
        }
    }

    private fun generate(length: Int, pool: String): String {
        val sb = StringBuilder(length)
        repeat(length) {
            sb.append(pool[Random.nextInt(pool.length)])
        }
        return sb.toString()
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
