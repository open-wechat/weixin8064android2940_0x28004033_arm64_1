package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class nq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f107608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f107609e;

    public nq(nr nrVar, int i16) {
        this.f107608d = nrVar;
        this.f107609e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ks ksVar = this.f107608d.U;
        if (ksVar != null) {
            ksVar.k(this.f107609e, false);
        }
    }
}
