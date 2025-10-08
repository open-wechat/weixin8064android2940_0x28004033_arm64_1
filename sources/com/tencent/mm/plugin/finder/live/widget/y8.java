package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;

/* loaded from: classes9.dex */
public final class y8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f113683d;

    public y8(p9 p9Var) {
        this.f113683d = p9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        p9 p9Var = this.f113683d;
        androidx.recyclerview.widget.h3 h3VarO0 = p9Var.f112797g.o0(ph5.n0.a0(p9Var.f112800j, p9Var.f112801k));
        p9Var.f112797g.smoothScrollBy(((h3VarO0 == null || (view = h3VarO0.itemView) == null) ? 0 : ah0.v.s(view)[0]) - p9Var.f112809s, 0);
    }
}
