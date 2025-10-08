package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class p2 {

    /* renamed from: a */
    public static final p2 f72131a = new p2();

    public final int a() {
        if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_SHOW_NEW_BOOLEAN, false)) {
            return 1;
        }
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_REASON_INT, 0)).intValue();
        return iIntValue > 0 ? iIntValue + 1 : iIntValue;
    }

    public final void b(String str, long j16, int i16, int i17) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[5];
        objArr[0] = 1;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[1] = str;
        objArr[2] = Long.valueOf(j16);
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = Integer.valueOf(i17);
        g0Var.c(14112, objArr);
    }
}
