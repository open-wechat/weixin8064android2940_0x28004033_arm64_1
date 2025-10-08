package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class g9 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o9 f110670d;

    public g9(o9 o9Var) {
        this.f110670d = o9Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        o9 o9Var = this.f110670d;
        g4Var.d(10001, o9Var.getContext().getResources().getColor(R.color.Red_100), o9Var.getContext().getResources().getString(R.string.eif));
    }
}
