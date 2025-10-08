package com.tencent.mm.plugin.finder.feed;

import android.view.View;

/* loaded from: classes2.dex */
public final class p1 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f102842d;

    public p1(b2 b2Var) {
        this.f102842d = b2Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        q2 q2Var = (q2) this.f102842d;
        q2Var.getClass();
        int iX = i16 - ((c75.n0) adapter).X();
        n1 n1VarE = q2Var.e();
        n1VarE.f102684e.F3(new p2(iX, q2Var, i16, view));
    }
}
