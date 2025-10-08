package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes.dex */
public final class o1 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f96951d;

    /* renamed from: e */
    public final /* synthetic */ RoundedCornerFrameLayout f96952e;

    public o1(com.tencent.mm.ui.widget.dialog.i1 i1Var, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f96951d = i1Var;
        this.f96952e = roundedCornerFrameLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f96951d;
        i1Var.o(null);
        i1Var.o(this.f96952e);
    }
}
