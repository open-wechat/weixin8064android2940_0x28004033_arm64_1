package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes9.dex */
public final class b9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f111319d;

    public b9(p9 p9Var) {
        this.f111319d = p9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p9 p9Var = this.f111319d;
        p9Var.f112794d.setVisibility(0);
        kotlinx.coroutines.q2 q2Var = p9Var.f112807q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        p9.b(p9Var);
    }
}
