package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f166269d;

    public b0(c0 c0Var) {
        this.f166269d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "on stop voip", null);
        c0 c0Var = this.f166269d;
        c0Var.f166711o = true;
        c0Var.y();
    }
}
