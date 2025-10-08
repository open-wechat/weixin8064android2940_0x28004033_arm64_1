package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class u6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x6 f142665d;

    public u6(x6 x6Var) {
        this.f142665d = x6Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        x6 x6Var = this.f142665d;
        g4Var.f(x6Var.f142716e, x6Var.getContext().getResources().getString(R.string.h4o));
        g4Var.d(x6Var.f142717f, x6Var.getColor(R.color.f35373ac), x6Var.getContext().getResources().getString(R.string.h4n));
    }
}
