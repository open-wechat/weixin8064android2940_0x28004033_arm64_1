package com.tencent.mm.plugin.game;

/* loaded from: classes6.dex */
public final class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f130299d;

    public c1(i1 i1Var) {
        this.f130299d = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        Thread.sleep(5000L);
        i1 i1Var = this.f130299d;
        if (i1Var.f131055g) {
            return;
        }
        i1.aa(i1Var);
    }
}
