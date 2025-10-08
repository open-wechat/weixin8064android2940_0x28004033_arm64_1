package com.tencent.mm.booter;

import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final /* synthetic */ class CoreService$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        l lVar = CoreService.f60326v;
        boolean z16 = com.tencent.mm.sdk.platformtools.a3.f181967h;
        boolean zSa = ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).sa(z9.f182649a);
        if (z16 || !zSa) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreService", "pull up main proc: push_init, standby=" + z16 + ", alive=" + zSa, null);
            n.b("push_init");
        }
    }
}
