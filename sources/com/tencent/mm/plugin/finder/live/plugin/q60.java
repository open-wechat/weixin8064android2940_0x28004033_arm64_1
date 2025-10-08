package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class q60 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y60 f107930d;

    public q60(y60 y60Var) {
        this.f107930d = y60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y60 y60Var = this.f107930d;
        y60Var.F.removeCallbacks(y60Var.G);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveScreenClearPlugin", "autoClearScreen business(LiveCommonSlice::class.java).screenClear:" + ((zd2.v0) y60Var.P0(zd2.v0.class)).D1, null);
        if (((zd2.v0) y60Var.P0(zd2.v0.class)).D1) {
            return;
        }
        y60Var.t1(true);
    }
}
