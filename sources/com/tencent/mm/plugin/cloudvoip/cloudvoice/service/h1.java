package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f90478d;

    public h1(o2 o2Var) {
        this.f90478d = o2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o2 o2Var = this.f90478d;
        if (o2Var.f90570n != n2.NotInRoom || o2Var.Q) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: still not join room in %d ms. directly release", 180000L);
        o2Var.o(true);
    }
}
