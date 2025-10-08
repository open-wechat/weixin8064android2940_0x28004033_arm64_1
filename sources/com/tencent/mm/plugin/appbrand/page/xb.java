package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class xb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fc f82158d;

    /* renamed from: e */
    public final /* synthetic */ fc f82159e;

    /* renamed from: f */
    public final /* synthetic */ boolean f82160f;

    public xb(fc fcVar, fc fcVar2, boolean z16) {
        this.f82158d = fcVar;
        this.f82159e = fcVar2;
        this.f82160f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc fcVar = this.f82158d;
        if (fcVar.f81531a.isRunning()) {
            this.f82159e.f81532b.setPullDownEnabled(this.f82160f);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(fcVar.f81533c, "runOnUiThread in ui-thread PageView destroyed", null);
        }
    }
}
