package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.sdk.platformtools.x8;
import tq4.lf;

/* loaded from: classes8.dex */
public final class i2 implements ud.n, ud.q {

    /* renamed from: b */
    public static final i2 f82800b = new i2();

    @Override // ud.q
    public String a() {
        boolean z16 = x8.f182599a;
        return b(System.currentTimeMillis());
    }

    public String b(long j16) {
        String strA;
        String[] strArr = new String[5];
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            strA = rg0.j1.b().j();
            kotlin.jvm.internal.o.d(strA);
        } else {
            strA = rj.v.a(rg0.m.i());
            kotlin.jvm.internal.o.d(strA);
        }
        strArr[0] = "hash=".concat(strA);
        strArr[1] = "ts=" + j16;
        strArr[2] = "host=";
        strArr[3] = "version=" + lf.f366626g;
        strArr[4] = "device=2";
        String strK = ym5.l.k(strArr, "&");
        kotlin.jvm.internal.o.f(strK, "join(...)");
        return strK;
    }
}
