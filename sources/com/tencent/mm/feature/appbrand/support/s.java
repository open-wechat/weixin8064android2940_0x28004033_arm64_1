package com.tencent.mm.feature.appbrand.support;

/* loaded from: classes8.dex */
public final class s implements yr.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.task.n f62010d;

    public s(com.tencent.mm.plugin.appbrand.task.n nVar) {
        this.f62010d = nVar;
    }

    @Override // yr.c
    /* renamed from: a */
    public boolean getF61942f() {
        return this.f62010d.f83889i == com.tencent.luggage.sdk.launching.p.HEADLESS;
    }

    @Override // yr.c
    /* renamed from: b */
    public String getF61940d() {
        return this.f62010d.f29200a;
    }

    @Override // yr.c
    /* renamed from: c */
    public yr.d getF61941e() {
        return this.f62010d.f83893m ? yr.d.WAGAME : yr.d.WASERVICE;
    }
}
