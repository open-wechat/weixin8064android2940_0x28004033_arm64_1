package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class cc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fc f81460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fc f81461e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f81462f;

    public cc(fc fcVar, fc fcVar2, String str) {
        this.f81460d = fcVar;
        this.f81461e = fcVar2;
        this.f81462f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc fcVar = this.f81460d;
        if (fcVar.f81531a.isRunning()) {
            this.f81461e.f81532b.setPullDownText(this.f81462f);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(fcVar.f81533c, "runOnUiThread in ui-thread PageView destroyed", null);
        }
    }
}
