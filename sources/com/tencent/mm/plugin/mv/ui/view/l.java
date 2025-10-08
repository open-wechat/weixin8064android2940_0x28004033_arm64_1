package com.tencent.mm.plugin.mv.ui.view;

import android.util.DisplayMetrics;

/* loaded from: classes8.dex */
public class l extends androidx.recyclerview.widget.l1 {
    @Override // androidx.recyclerview.widget.l1
    public int g(int i16, int i17, int i18, int i19, int i26) {
        return i18 - i16;
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        return 50.0f / displayMetrics.densityDpi;
    }
}
