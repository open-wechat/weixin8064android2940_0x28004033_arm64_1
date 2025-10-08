package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class dc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fc f81492d;

    /* renamed from: e */
    public final /* synthetic */ fc f81493e;

    public dc(fc fcVar, fc fcVar2) {
        this.f81492d = fcVar;
        this.f81493e = fcVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc fcVar = this.f81492d;
        if (!fcVar.f81531a.isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.e(fcVar.f81533c, "runOnUiThread in ui-thread PageView destroyed", null);
            return;
        }
        fc fcVar2 = this.f81493e;
        com.tencent.mm.sdk.platformtools.m2.j(fcVar2.f81533c, "AppBrandPullDown OnUiThread startPullDownRefresh appId:" + fcVar2.f81531a.getAppId() + " url:" + fcVar2.f81531a.e1(), null);
        try {
            if (fcVar2.f81531a.L.getWebScrollY() != 0) {
                fcVar2.f81531a.L.z0();
            }
            fcVar2.f81532b.g(true);
            fcVar2.f81532b.f();
        } catch (NullPointerException e16) {
            com.tencent.mm.sdk.platformtools.m2.e(fcVar2.f81533c, "AppBrandPullDown OnUiThread startPullDownRefresh appId:" + fcVar2.f81531a.getAppId() + " url:" + fcVar2.f81531a.e1() + " e:" + e16, null);
            throw e16;
        }
    }
}
