package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes2.dex */
public final class sp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dq f113147d;

    public sp(dq dqVar) {
        this.f113147d = dqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b32.j1 j1Var = this.f113147d.f111613m;
        if (j1Var != null) {
            ((um2.b) j1Var).e();
        }
    }
}
