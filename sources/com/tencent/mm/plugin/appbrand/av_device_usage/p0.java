package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class p0 implements b41.g {

    /* renamed from: e, reason: collision with root package name */
    public static final p0 f72320e;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b41.g f72321d;

    static {
        p0 p0Var = new p0();
        f72320e = p0Var;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean zA = vs4.c.a();
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var != null) {
            zA = ((oy1.e) e0Var).Na(iw1.c0.clicfg_android_appbrand_enable_av_device_usage_service_2, zA);
        }
        if (zA) {
            uc.f.e(b41.g.class, p0Var);
        }
    }

    public p0() {
        this.f72321d = a3.q() ? q.f72322d : f.f72290d;
    }

    @Override // b41.g
    public boolean F() {
        return this.f72321d.F();
    }

    @Override // b41.g
    public b41.c R3(b41.d scene, b41.h hVar) {
        kotlin.jvm.internal.o.g(scene, "scene");
        return this.f72321d.R3(scene, hVar);
    }

    @Override // b41.g
    public void T(b41.d scene, boolean z16, String token) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(token, "token");
        this.f72321d.T(scene, z16, token);
    }
}
