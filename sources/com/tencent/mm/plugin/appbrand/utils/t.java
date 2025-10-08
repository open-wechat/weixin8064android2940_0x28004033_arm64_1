package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public abstract class t {
    public static final String a(int i16) {
        ud.n nVar = ud.m.f372152a;
        if (nVar != null) {
            boolean z16 = x8.f182599a;
            return ((com.tencent.mm.plugin.appbrand.report.i2) nVar).b(System.currentTimeMillis());
        }
        String strA = rj.v.a(i16);
        kotlin.jvm.internal.o.f(strA, "getString(...)");
        boolean z17 = x8.f182599a;
        return ph5.n0.e0(ph5.c0.i(strA, String.valueOf(System.currentTimeMillis())), "_", null, null, 0, null, null, 62, null);
    }

    public static final boolean b(String str) {
        return !(str == null || str.length() == 0);
    }
}
