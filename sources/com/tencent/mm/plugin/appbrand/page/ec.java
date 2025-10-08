package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class ec implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fc f81511d;

    /* renamed from: e */
    public final /* synthetic */ fc f81512e;

    public ec(fc fcVar, fc fcVar2) {
        this.f81511d = fcVar;
        this.f81512e = fcVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc fcVar = this.f81511d;
        if (!fcVar.f81531a.isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.e(fcVar.f81533c, "runOnUiThread in ui-thread PageView destroyed", null);
            return;
        }
        final i8 i8Var = this.f81512e.f81532b;
        i8Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - i8Var.H;
        if (jCurrentTimeMillis < 1000) {
            i8Var.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.i8$$b
                @Override // java.lang.Runnable
                public final void run() {
                    i8Var.a();
                }
            }, Math.max(0L, 1000 - jCurrentTimeMillis));
        } else {
            i8Var.a();
        }
    }
}
