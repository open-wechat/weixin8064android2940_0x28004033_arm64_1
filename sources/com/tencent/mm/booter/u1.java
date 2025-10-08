package com.tencent.mm.booter;

/* loaded from: classes4.dex */
public final class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final u1 f60669d = new u1();

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.NotifyReceiver", "do delay notify task", null);
        w1.f60676a.a();
        ql3.f.INSTANCE.idkeyStat(99L, 215L, 1L, false);
    }
}
