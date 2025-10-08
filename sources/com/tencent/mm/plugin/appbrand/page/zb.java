package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class zb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fc f82217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fc f82218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f82219f;

    public zb(fc fcVar, fc fcVar2, boolean z16) {
        this.f82217d = fcVar;
        this.f82218e = fcVar2;
        this.f82219f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc fcVar = this.f82217d;
        if (fcVar.f81531a.isRunning()) {
            this.f82218e.f81532b.requestDisallowInterceptTouchEvent(this.f82219f);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(fcVar.f81533c, "runOnUiThread in ui-thread PageView destroyed", null);
        }
    }
}
