package com.tencent.mm.ui;

import android.widget.TextView;

/* loaded from: classes6.dex */
public abstract class f {
    public static boolean a() {
        return qy1.d.g().i("clicfg_actionbar_title_text_size_default_switch", 1, true, false) == 1;
    }

    public static void b(TextView textView, int i16) {
        if (a() && textView != null) {
            textView.setTextSize(0, is4.a.f(textView.getContext(), i16));
        }
    }
}
