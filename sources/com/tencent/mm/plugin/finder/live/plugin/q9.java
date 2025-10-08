package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class q9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f107961d;

    public q9(s9 s9Var) {
        this.f107961d = s9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sh0.f fVar;
        th0.q qVarA1 = this.f107961d.A1();
        if (qVarA1 == null || (fVar = qVarA1.f221503t) == null) {
            return;
        }
        ((sh0.t) fVar).j(qb2.nc.f334681a.G());
    }
}
