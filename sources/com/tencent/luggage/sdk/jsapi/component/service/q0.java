package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f29023d;

    public q0(z zVar) {
        this.f29023d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var;
        m2.j("Luggage.BaseAppBrandServiceLogic", "hy: base service js runtime post created run", null);
        z zVar = this.f29023d;
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var2 = (com.tencent.mm.plugin.appbrand.jsruntime.l0) zVar.L(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
        if (l0Var2 == null) {
            m2.e("Luggage.BaseAppBrandServiceLogic", "hy: v8 not ready or released!", null);
            return;
        }
        if (zVar.f29072o == null) {
            l0Var = l0Var2;
        } else if (l0Var2.B() != 0) {
            s0 s0Var = zVar.f29072o;
            long jQ = l0Var2.Q();
            long jL = l0Var2.L();
            long jB = l0Var2.B();
            l0Var = l0Var2;
            nh5.a.b(null, new Long(0L), new Long(s0Var.f29031a));
            s0Var.f29031a = s0Var.f29034d.initCronetJsBinding(jQ, jL, jB);
        } else {
            l0Var = l0Var2;
            m2.e("Luggage.BaseAppBrandServiceLogic", "uv_ptr is null. cronet binding init failed", null);
            zVar.f29072o = null;
        }
        zVar.f29066f.f28912a.notifyBindTo(l0Var.Q(), l0Var.L(), l0Var.B());
        if (zVar.X()) {
            zVar.f29066f.f28912a.notifyBindConsoleTo(l0Var.Q(), l0Var.L(), l0Var.B());
        }
        zVar.f29066f.f28913b.a(l0Var.Q(), l0Var.L());
        com.tencent.mm.plugin.appbrand.jsruntime.v vVar = (com.tencent.mm.plugin.appbrand.jsruntime.v) zVar.L(com.tencent.mm.plugin.appbrand.jsruntime.v.class);
        if (vVar != null) {
            vVar.D(new p0(this));
        } else {
            m2.s("Luggage.BaseAppBrandServiceLogic", "hy: buffer url addon not exist!", null);
        }
    }
}
