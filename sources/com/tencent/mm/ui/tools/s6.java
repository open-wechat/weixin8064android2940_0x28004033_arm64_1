package com.tencent.mm.ui.tools;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes8.dex */
public abstract class s6 {
    public static void a(Context context, ViewGroup viewGroup, View view, View view2, View view3, int i16) {
        b(context, viewGroup, view, view2, view3, i16, 0.0f, false);
    }

    public static void b(Context context, ViewGroup viewGroup, View view, View view2, View view3, int i16, float f16, boolean z16) {
        if (viewGroup == null) {
            return;
        }
        viewGroup.post(new p6(view, view3, context, i16, view2, f16, viewGroup, z16));
    }
}
