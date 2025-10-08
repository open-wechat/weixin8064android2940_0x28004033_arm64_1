package com.tencent.mm.plugin.appbrand.utils;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public abstract class u4 {
    public static int[] a(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var) {
        nb1.g gVarK0 = c0Var.getRuntime() != null ? c0Var.getRuntime().k0() : null;
        DisplayMetrics vDisplayMetrics = gVarK0 != null ? gVarK0.getVDisplayMetrics() : c0Var.getF139119d().getResources().getDisplayMetrics();
        return new int[]{vDisplayMetrics.widthPixels, vDisplayMetrics.heightPixels};
    }

    public static int[] b(com.tencent.mm.plugin.appbrand.y yVar) {
        int[] iArrA;
        p5 p5VarA = pf.a(yVar);
        FrameLayout frameLayout = p5VarA == null ? null : p5VarA.I;
        if (frameLayout != null && frameLayout.isLaidOut()) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.UIUtil", "getWindowWidthHeight Method: normal", null);
            iArrA = new int[]{frameLayout.getWidth(), frameLayout.getHeight()};
        } else if (yVar.getF139119d() instanceof Activity) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.UIUtil", "getWindowWidthHeight Method: windowAndroid", null);
            DisplayMetrics vDisplayMetrics = yVar.e0().getVDisplayMetrics();
            int i16 = vDisplayMetrics.widthPixels;
            if (i16 <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.UIUtil", "getWindowWidthHeight try Method(windowAndroid) but width<=0, use Method(Screen) instead", null);
                iArrA = a(yVar);
            } else {
                iArrA = new int[]{i16, vDisplayMetrics.heightPixels};
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.UIUtil", "getWindowWidthHeight Method: Screen", null);
            iArrA = a(yVar);
        }
        int i17 = iArrA[0];
        int i18 = iArrA[1];
        return iArrA;
    }

    public static boolean c(View view) {
        Activity activityA;
        return (view == null || (activityA = mt4.a.a(view.getContext())) == null || !activityA.isInMultiWindowMode()) ? false : true;
    }
}
