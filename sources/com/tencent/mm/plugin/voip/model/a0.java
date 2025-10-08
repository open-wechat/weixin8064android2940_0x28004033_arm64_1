package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f166266d;

    public a0(c0 c0Var) {
        this.f166266d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "on release camera", null);
        c0 c0Var = this.f166266d;
        c0Var.f166712p = true;
        c0Var.y();
    }
}
