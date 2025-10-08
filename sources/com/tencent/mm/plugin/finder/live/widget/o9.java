package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes9.dex */
public final class o9 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ p9 f112692d;

    public o9(p9 p9Var) {
        this.f112692d = p9Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        p9 p9Var = this.f112692d;
        kotlinx.coroutines.q2 q2Var = p9Var.f112807q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        p9Var.e();
        p9Var.d();
    }
}
