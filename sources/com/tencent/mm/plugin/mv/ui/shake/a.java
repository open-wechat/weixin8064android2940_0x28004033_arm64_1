package com.tencent.mm.plugin.mv.ui.shake;

import android.util.DisplayMetrics;
import androidx.recyclerview.widget.l1;

/* loaded from: classes3.dex */
public final class a extends l1 {
    @Override // androidx.recyclerview.widget.l1
    public int g(int i16, int i17, int i18, int i19, int i26) {
        return (i18 + ((i19 - i18) / 2)) - (i16 + ((i17 - i16) / 2));
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        kotlin.jvm.internal.o.g(displayMetrics, "displayMetrics");
        return 600.0f / displayMetrics.densityDpi;
    }
}
