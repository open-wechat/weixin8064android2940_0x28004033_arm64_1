package com.tencent.mm.pluginsdk.ui.span;

import android.text.SpannableString;
import android.widget.TextView;

/* loaded from: classes.dex */
public abstract class d1 {
    public static final void a(TextView textView, di5.l onSpanClick) {
        kotlin.jvm.internal.o.g(textView, "<this>");
        kotlin.jvm.internal.o.g(onSpanClick, "onSpanClick");
        SpannableString spannableString = new SpannableString(textView.getText());
        spannableString.setSpan(new c1(onSpanClick), 0, spannableString.length(), 17);
        textView.setText(spannableString);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        a0.g(textView, spannableString);
    }
}
