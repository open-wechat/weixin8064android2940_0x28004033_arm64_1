package com.tencent.mm.plugin.appbrand;

import java.util.Objects;

/* loaded from: classes8.dex */
public abstract class x implements com.tencent.mm.plugin.appbrand.jsapi.k {

    /* renamed from: a, reason: collision with root package name */
    public final ib1.g f86857a;

    /* renamed from: b, reason: collision with root package name */
    public final r11.h f86858b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f86859c;

    public x(AppBrandRuntime appBrandRuntime, com.tencent.mm.plugin.appbrand.jsapi.l lVar, ib1.g gVar) {
        Objects.requireNonNull(lVar);
        this.f86859c = lVar;
        Objects.requireNonNull(gVar);
        this.f86857a = gVar;
        r11.h hVar = appBrandRuntime.M;
        Objects.requireNonNull(hVar);
        this.f86858b = hVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.k
    public void b(com.tencent.mm.plugin.appbrand.jsapi.m5 m5Var, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, com.tencent.mm.plugin.appbrand.jsapi.j jVar) {
        try {
            e(m5Var, c0Var, jVar);
        } catch (NullPointerException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandComponentInterceptor", e16, "onDispatchImpl %s", m5Var.k());
        }
    }

    public final void e(com.tencent.mm.plugin.appbrand.jsapi.m5 m5Var, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, com.tencent.mm.plugin.appbrand.jsapi.j jVar) {
        r11.h hVar = this.f86858b;
        if (hVar.f341413a.f341408y.get()) {
            jVar.b("fail:interrupted");
            return;
        }
        String strK = m5Var.k();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f86859c;
        boolean zC = lVar.c(strK, c0Var);
        boolean z16 = true;
        if (!zC) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentInterceptor", "onDispatch, event[%s], appId[%s], envStopped", m5Var.k(), lVar.getAppId());
            jVar.b("fail:interrupted");
            return;
        }
        r11.b bVarB = hVar.b();
        boolean zA = this.f86857a.a(lVar, m5Var.getClass());
        boolean z17 = r11.b.SUSPEND == bVarB || zA;
        ib1.r0 r0Var = ib1.q0.f269137a;
        if (r0Var != null && r0Var.h4(m5Var)) {
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandComponentInterceptor", "dispatchToService, canSend %B, event %s, state %s, hasPermission %b", Boolean.valueOf(z17), m5Var.k(), bVarB, Boolean.valueOf(zA));
            if (vs4.c.a()) {
                if (m5Var.k().equals(q61.a.NAME)) {
                    m5Var.k();
                    m5Var.o().getClass();
                } else {
                    m5Var.k();
                    m5Var.o();
                }
            }
        }
        if (z17) {
            jVar.a();
        } else {
            jVar.b("fail:access denied");
        }
    }
}
