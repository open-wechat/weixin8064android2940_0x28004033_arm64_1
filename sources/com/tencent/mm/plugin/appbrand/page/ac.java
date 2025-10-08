package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class ac implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fc f81361d;

    /* renamed from: e */
    public final /* synthetic */ fc f81362e;

    /* renamed from: f */
    public final /* synthetic */ db1.g f81363f;

    /* renamed from: g */
    public final /* synthetic */ int f81364g;

    public ac(fc fcVar, fc fcVar2, db1.g gVar, int i16) {
        this.f81361d = fcVar;
        this.f81362e = fcVar2;
        this.f81363f = gVar;
        this.f81364g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc fcVar = this.f81361d;
        if (!fcVar.f81531a.isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.e(fcVar.f81533c, "runOnUiThread in ui-thread PageView destroyed", null);
            return;
        }
        i8 i8Var = this.f81362e.f81532b;
        i8Var.setBackgroundTextStyle(this.f81363f.name().toLowerCase());
        i8Var.setPullDownBackgroundColor(this.f81364g);
    }
}
