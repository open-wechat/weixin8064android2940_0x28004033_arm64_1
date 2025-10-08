package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class b0 {
    public static final void a(View view, int i16) {
        kotlin.jvm.internal.o.g(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i16;
        view.setLayoutParams(layoutParams);
    }
}
