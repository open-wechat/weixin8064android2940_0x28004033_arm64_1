package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class uc implements j11.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f80369a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sc f80370b;

    public uc(sc scVar) {
        this.f80370b = scVar;
    }

    @Override // j11.z0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WeAppOpenActivityStartHelper", "onAppBrandProcessDied", null);
        g(false);
    }

    @Override // j11.z0
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WeAppOpenActivityStartHelper", "onAppBrandPreconditionError", null);
        g(false);
    }

    @Override // j11.z0
    public void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WeAppOpenActivityStartHelper", "onTriggerHalfScreenShare, token: " + str, null);
    }

    @Override // j11.z0
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WeAppOpenActivityStartHelper", "onAppBrandUIEnter", null);
        g(true);
    }

    @Override // j11.z0
    public void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WeAppOpenActivityStartHelper", "onAppBrandUIExit, isFinish: " + z16, null);
    }

    @Override // j11.z0
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WeAppOpenActivityStartHelper", "onStartAppBrandUI", null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        tc tcVar = new tc(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(tcVar, 5000L, false);
    }

    public final void g(boolean z16) {
        if (this.f80369a.compareAndSet(false, true)) {
            ue1.o oVar = (ue1.o) this.f80370b;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WmpfVoipCallInProxyActivity", "enterWxaVoipCallingPage for appId:" + oVar.f372588a + ", instanceId:" + oVar.f372589b + ", success:" + z16, null);
            oVar.f372590c.finish();
            com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
            if (b5Var != null) {
                ((oc) b5Var).Na(this);
            }
        }
    }
}
