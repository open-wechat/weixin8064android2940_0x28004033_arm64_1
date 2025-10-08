package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes8.dex */
public final class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f71002d;

    public z1(n1 n1Var) {
        this.f71002d = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n1 n1Var = this.f71002d;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandZombieTaskKiller", "check with scene:" + n1Var, null);
            a2.aa(a2.f70660d, n1Var);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandZombieTaskKiller", "checkAndKillZombieTasks get exception:" + th6, null);
        }
    }
}
