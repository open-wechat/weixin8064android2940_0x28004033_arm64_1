package com.tencent.mm.plugin.remittance.ui;

import com.tencent.mm.plugin.appbrand.launching.oc;

/* loaded from: classes10.dex */
public class t5 implements j11.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w5 f148651a;

    public t5(w5 w5Var) {
        this.f148651a = w5Var;
    }

    @Override // j11.z0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "onAppBrandProcessDied", null);
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Na(this);
    }

    @Override // j11.z0
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "onAppBrandPreconditionError", null);
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Na(this);
    }

    @Override // j11.z0
    public void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "onTriggerHalfScreenShare", null);
    }

    @Override // j11.z0
    public void d() {
    }

    @Override // j11.z0
    public void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "onAppBrandUIExit\uff1a%s", Boolean.valueOf(z16));
        this.f148651a.f148694c.T6(0);
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Na(this);
    }
}
