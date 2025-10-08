package com.tencent.mm.plugin.appbrand;

import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class zf {
    public static AppBrandSysConfigLU a(yf yfVar, h21.b5 b5Var) {
        ((h21.r3) yfVar).getClass();
        AppBrandSysConfigWC appBrandSysConfigWC = new AppBrandSysConfigWC();
        appBrandSysConfigWC.f258266d = b5Var.field_nickname;
        appBrandSysConfigWC.f258268f = b5Var.field_smallHeadURL;
        appBrandSysConfigWC.f258267e = b5Var.field_appId;
        appBrandSysConfigWC.f258269g = b5Var.E0().f258385a.f72991g;
        appBrandSysConfigWC.E = b5Var.E0().f258385a.f72992h;
        appBrandSysConfigWC.H = b5Var.E0().f258385a.f72995n;
        appBrandSysConfigWC.I = b5Var.E0().f258385a.f72996o;
        appBrandSysConfigWC.f28825J = b5Var.E0().f258385a.f72997p;
        appBrandSysConfigWC.K = b5Var.E0().f258385a.f72998q;
        appBrandSysConfigWC.L = b5Var.E0().f258385a.f72999r;
        appBrandSysConfigWC.G = b5Var.E0().f258385a.f72994m;
        appBrandSysConfigWC.F = b5Var.E0().f258385a.f72993i;
        appBrandSysConfigWC.M = b5Var.E0().f258385a.M;
        ArrayList arrayList = new ArrayList();
        List list = b5Var.D0().f258293f;
        if (list != null) {
            arrayList.addAll(list);
        }
        appBrandSysConfigWC.P = arrayList;
        ArrayList arrayList2 = new ArrayList();
        List list2 = b5Var.D0().f258294g;
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
        appBrandSysConfigWC.Q = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        List list3 = b5Var.D0().f258296i;
        if (list3 != null) {
            arrayList3.addAll(list3);
        }
        appBrandSysConfigWC.S = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        List list4 = b5Var.D0().f258295h;
        if (list4 != null) {
            arrayList4.addAll(list4);
        }
        appBrandSysConfigWC.R = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        List list5 = b5Var.D0().f258297j;
        if (list5 != null) {
            arrayList5.addAll(list5);
        }
        appBrandSysConfigWC.T = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        List list6 = b5Var.D0().f258298k;
        if (list6 != null) {
            arrayList6.addAll(list6);
        }
        appBrandSysConfigWC.U = arrayList6;
        appBrandSysConfigWC.f28826p0 = b5Var.D0().f258288a;
        appBrandSysConfigWC.f258275p = b5Var.E0().f258385a.f73004w;
        appBrandSysConfigWC.f258276q = b5Var.E0().f258385a.f73005x;
        appBrandSysConfigWC.V = b5Var.E0().f258385a.f73006y;
        appBrandSysConfigWC.Z = new String[]{b5Var.field_roundedSquareIconURL, b5Var.field_brandIconURL, b5Var.field_bigHeadURL};
        String str = appBrandSysConfigWC.f258267e;
        com.tencent.mm.sdk.platformtools.r4 r4Var = h21.s0.f258367a;
        String str2 = str + "_AppDebugEnabled";
        com.tencent.mm.sdk.platformtools.r4 r4Var2 = h21.s0.f258367a;
        appBrandSysConfigWC.f28828w = r4Var2.getBoolean(str2, false) || r4Var2.getBoolean("ENABLE_ALL_APP_DEBUG", false);
        return appBrandSysConfigWC;
    }
}
