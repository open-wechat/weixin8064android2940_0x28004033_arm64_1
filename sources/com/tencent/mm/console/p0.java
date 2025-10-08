package com.tencent.mm.console;

/* loaded from: classes10.dex */
public class p0 implements Runnable {
    public p0(q0 q0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "wakeTaskManuallyAsync", null);
        io1.l0 l0Var = io1.l0.f271564a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "wakeTaskManually", null);
        io1.l0.f271568e = false;
        l0Var.n();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "wakeTaskManuallyAsync done", null);
    }
}
