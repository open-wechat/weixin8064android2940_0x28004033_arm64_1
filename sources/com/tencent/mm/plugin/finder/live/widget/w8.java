package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;

/* loaded from: classes9.dex */
public final class w8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f113510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f113511e;

    public w8(p9 p9Var, int i16) {
        this.f113510d = p9Var;
        this.f113511e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        p9 p9Var = this.f113510d;
        androidx.recyclerview.widget.h3 h3VarO0 = p9Var.f112797g.o0(this.f113511e);
        p9Var.f112797g.scrollBy((h3VarO0 == null || (view = h3VarO0.itemView) == null) ? 0 : ah0.v.s(view)[0], 0);
    }
}
