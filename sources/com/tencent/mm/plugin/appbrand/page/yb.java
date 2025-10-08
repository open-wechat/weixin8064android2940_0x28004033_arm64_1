package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class yb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fc f82192d;

    /* renamed from: e */
    public final /* synthetic */ fc f82193e;

    /* renamed from: f */
    public final /* synthetic */ boolean f82194f;

    public yb(fc fcVar, fc fcVar2, boolean z16) {
        this.f82192d = fcVar;
        this.f82193e = fcVar2;
        this.f82194f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc fcVar = this.f82192d;
        if (!fcVar.f81531a.isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.e(fcVar.f81533c, "runOnUiThread in ui-thread PageView destroyed", null);
            return;
        }
        fc fcVar2 = this.f82193e;
        i8 i8Var = fcVar2.f81532b;
        boolean z16 = this.f82194f;
        i8Var.setPullDownEnabled(z16);
        fcVar2.f81532b.g(z16);
    }
}
