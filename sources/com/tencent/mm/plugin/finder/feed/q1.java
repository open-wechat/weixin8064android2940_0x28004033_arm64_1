package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f102919d;

    public q1(b2 b2Var) {
        this.f102919d = b2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi2.a1 a1Var = ((l2) this.f102919d.e()).f102684e;
        a1Var.getClass();
        d05.e.launch$default(a1Var, null, null, new hi2.p0(a1Var, null), 3, null);
    }
}
