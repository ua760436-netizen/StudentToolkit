package com.studenttoolkit

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.widget.*

class MainActivity : Activity() {
    private var onHome = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun screen(title: String): LinearLayout {
        val box = LinearLayout(this)
        box.orientation = LinearLayout.VERTICAL
        box.setPadding(48, 48, 48, 48)
        val heading = TextView(this)
        heading.text = title
        heading.textSize = 26f
        box.addView(heading)
        val root = ScrollView(this)
        root.fitsSystemWindows = true
        root.addView(box)
        setContentView(root)
        return box
    }

    private fun button(box: LinearLayout, label: String, action: () -> Unit) {
        val b = Button(this)
        b.text = label
        b.setOnClickListener { action() }
        box.addView(b)
    }

    private fun input(box: LinearLayout, hintText: String): EditText {
        val e = EditText(this)
        e.hint = hintText
        e.inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        box.addView(e)
        return e
    }

    private fun showHome() {
        onHome = true
        val box = screen("Student Toolkit")
        button(box, "Percentage Calculator") { showPercentage() }
    }

    private fun showPercentage() {
        onHome = false
        val box = screen("Percentage Calculator")
        val obtained = input(box, "Obtained marks")
        val total = input(box, "Total marks")
        val result = TextView(this)
        result.textSize = 22f
        button(box, "Calculate") {
            val o = obtained.text.toString().toDoubleOrNull()
            val t = total.text.toString().toDoubleOrNull()
            result.text = if (o == null || t == null || t <= 0 || o > t) {
                "Sahi marks likhein"
            } else {
                val p = o * 100 / t
                val grade = when {
                    p >= 80 -> "A+"
                    p >= 70 -> "A"
                    p >= 60 -> "B"
                    p >= 50 -> "C"
                    p >= 40 -> "D"
                    else -> "Fail"
                }
                "Percentage: %.2f%%\nGrade: %s".format(p, grade)
            }
        }
        box.addView(result)
        button(box, "Back") { showHome() }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (onHome) super.onBackPressed() else showHome()
    }
}
