package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class q extends n {

    /* renamed from: f, reason: collision with root package name */
    public final fk.p f79115f;

    /* renamed from: g, reason: collision with root package name */
    public final fk.q0 f79116g;

    /* renamed from: h, reason: collision with root package name */
    public final int f79117h;

    public q(fk.q0 q0Var, int i16) {
        this.f79115f = q0Var.f230072b;
        this.f79116g = q0Var;
        this.f79117h = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.n
    public fk.p h0() {
        return this.f79115f;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.r
    public boolean l() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.r
    public int o() {
        return this.f79117h;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.n, com.tencent.mm.plugin.appbrand.jsruntime.k0
    public void pause() {
        m2.s("MicroMsg.AppBrandJ2V8SubContext", "AppBrandJ2V8SubContext can not pause", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.n, com.tencent.mm.plugin.appbrand.jsruntime.k0
    public void resume() {
        m2.s("MicroMsg.AppBrandJ2V8SubContext", "AppBrandJ2V8SubContext can not resume", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void setJsExceptionHandler(s sVar) {
        this.f79116g.f(this.f79117h, sVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.n
    public fk.q0 x0() {
        return this.f79116g;
    }
}
