package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes6.dex */
public final class g3 extends com.tencent.mm.app.k2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f88924d = true;

    @Override // com.tencent.mm.app.l2
    public synchronized void onAppBackground(String str) {
        this.f88924d = false;
        if (j3.f88965e == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebPrefetcherManifest", "onAppBackground localManager is null", null);
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        f3 f3Var = new f3(this);
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(f3Var, 30000L, false);
    }

    @Override // com.tencent.mm.app.l2
    public synchronized void onAppForeground(String str) {
        this.f88924d = true;
    }
}
