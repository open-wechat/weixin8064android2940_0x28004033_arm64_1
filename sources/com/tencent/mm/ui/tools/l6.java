package com.tencent.mm.ui.tools;

import android.view.View;

/* loaded from: classes3.dex */
public abstract class l6 {

    /* renamed from: a, reason: collision with root package name */
    public static final Float f197235a = Float.valueOf(0.7f);

    public static void a(View view) {
        b(view, f197235a.floatValue());
    }

    public static void b(View view, float f16) {
        if (view == null || f16 <= 0.0f || f16 >= 1.0f) {
            return;
        }
        view.setOnTouchListener(new k6(f16));
    }
}
