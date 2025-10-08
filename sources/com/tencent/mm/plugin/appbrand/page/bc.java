package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class bc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fc f81404d;

    /* renamed from: e */
    public final /* synthetic */ fc f81405e;

    /* renamed from: f */
    public final /* synthetic */ String f81406f;

    public bc(fc fcVar, fc fcVar2, String str) {
        this.f81404d = fcVar;
        this.f81405e = fcVar2;
        this.f81406f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc fcVar = this.f81404d;
        if (fcVar.f81531a.isRunning()) {
            this.f81405e.f81532b.setBackgroundTextStyle(this.f81406f);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(fcVar.f81533c, "runOnUiThread in ui-thread PageView destroyed", null);
        }
    }
}
