package com.tencent.mm.console;

/* loaded from: classes10.dex */
public class a5 implements Runnable {
    public a5(b5 b5Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "suspendTaskManuallySync", null);
        io1.l0.f271564a.l();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "suspendTaskManuallySync done", null);
    }
}
