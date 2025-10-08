package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes4.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f85196d = new f0();

    public f0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_miniprogram_loading_perf_when_splash, true);
        oh5.g gVar = g0.f85201a;
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandLoadingABTestHelper", "enableLoadingPerf, expt is %s", Boolean.valueOf(zNa));
        return Boolean.valueOf(zNa);
    }
}
