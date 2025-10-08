package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a */
    public static final k0 f70805a = new k0();

    /* renamed from: b */
    public static final oh5.g f70806b = oh5.h.a(j0.f70798d);

    public final com.tencent.mm.sdk.platformtools.r4 a() {
        return com.tencent.mm.sdk.platformtools.r4.H("AppBrandProcessSharedMMKV_" + c());
    }

    public final com.tencent.mm.sdk.platformtools.r4 b(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        return com.tencent.mm.sdk.platformtools.r4.H(name + '_' + c());
    }

    public final int c() {
        return rg0.j1.a() ? rg0.j1.b().h() : ((Number) ((oh5.n) f70806b).getValue()).intValue();
    }
}
