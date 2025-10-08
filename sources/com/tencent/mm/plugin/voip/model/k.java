package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f166642d;

    public k(n nVar) {
        this.f166642d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "on timeout, dismiss incoming card", null);
        n nVar = this.f166642d;
        bd4.z0.c(nVar.f166703d, false, false, false, 3, null);
        n.u(nVar, 3);
        nVar.B();
    }
}
