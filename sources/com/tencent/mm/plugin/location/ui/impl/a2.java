package com.tencent.mm.plugin.location.ui.impl;

/* loaded from: classes13.dex */
public class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f136079d;

    public a2(x1 x1Var) {
        this.f136079d = x1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrackMapUI", "stopLocateRunnable run() called", null);
        x1 x1Var = this.f136079d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrackMapUI", "doPause: hasClickTakeCarBtn:%s", Boolean.valueOf(x1Var.f136281x0));
        ru0.e eVar = x1Var.f136074w;
        if (eVar != null) {
            ((ru0.p) eVar).k(x1Var.f136199J);
        }
        b13.a1 a1Var = x1Var.S;
        if (a1Var != null) {
            a1Var.b();
        }
    }
}
