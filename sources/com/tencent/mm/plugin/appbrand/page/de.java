package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;

/* loaded from: classes8.dex */
public abstract class de {
    public static void a(ba baVar, ViewGroup viewGroup) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ViewGroup viewGroup2 = baVar.f81391a;
        if (viewGroup2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
            for (int childCount = viewGroup3.getChildCount() - 1; childCount >= 0; childCount--) {
                if (viewGroup3.getChildAt(childCount) == viewGroup2) {
                    viewGroup3.addView(viewGroup, childCount, new ViewGroup.LayoutParams(-1, -1));
                    return;
                }
            }
        }
    }
}
