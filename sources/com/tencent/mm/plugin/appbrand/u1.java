package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public final class u1 {

    /* renamed from: a, reason: collision with root package name */
    public static final u1 f84046a = new u1();

    public final void a(j11.w0 bundle, j11.v0 v0Var) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
        int iHashCode = bundle.hashCode();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreRenderColdStartService", "start with id:" + iHashCode + " username:" + bundle.f275950a + " appId:" + bundle.f275952b + " versionType:" + bundle.f275954c + " path:" + bundle.f275960f + " scene:" + bundle.f275967k, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.minigame.r.CTRL_INDEX, 0);
        String str = bundle.f275952b;
        if (str != null && com.tencent.mm.plugin.appbrand.launching.g5.f79741a.d(str)) {
            bundle.f275954c = 1;
        } else if (com.tencent.mm.plugin.appbrand.launching.g5.f79741a.e()) {
            bundle.f275954c = 2;
        }
        s1 s1Var = new s1(iHashCode, jElapsedRealtime, v0Var);
        new com.tencent.mm.plugin.appbrand.launching.precondition.k0(iHashCode, bundle, new t1(iHashCode, s1Var), s1Var, true, com.tencent.luggage.sdk.launching.p.PRE_RENDER).a();
    }
}
