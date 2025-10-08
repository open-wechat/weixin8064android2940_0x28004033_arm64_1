package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes6.dex */
public final class f3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g3 f88918d;

    public f3(g3 g3Var) {
        this.f88918d = g3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f88918d.f88924d) {
            return;
        }
        Object[] objArr = new Object[1];
        z2 z2Var = j3.f88965e;
        objArr[0] = z2Var != null ? Integer.valueOf(z2Var.hashCode()) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcherManifest", "onAppBackground releaseEngine %s", objArr);
        j3.f88961a.i();
    }
}
