package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p9;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public enum i1 {
    /* JADX INFO: Fake field, exist only in values array */
    X5,
    Sys,
    XWalk,
    Skyline,
    Invalid;


    /* renamed from: EF0 */
    i1 X5;

    public static i1 a(h7 h7Var) {
        boolean zIsXWalkKernel;
        boolean zJ0;
        i1 i1Var = Invalid;
        if (h7Var == null) {
            zJ0 = WebView.J0();
            zIsXWalkKernel = WebView.K0();
        } else {
            if (h7Var.m1()) {
                return Skyline;
            }
            p9 p9VarJ2 = h7Var.j2();
            if (p9VarJ2 == null) {
                return i1Var;
            }
            boolean zIsSysKernel = p9VarJ2.isSysKernel();
            zIsXWalkKernel = p9VarJ2.isXWalkKernel();
            zJ0 = zIsSysKernel;
        }
        boolean[] zArr = {zJ0, zIsXWalkKernel, false};
        int i16 = 0;
        for (int i17 = 0; i17 < 3; i17++) {
            if (zArr[i17]) {
                i16++;
            }
        }
        if (i16 == 1) {
            return zIsXWalkKernel ? XWalk : Sys;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return i1Var;
    }
}
