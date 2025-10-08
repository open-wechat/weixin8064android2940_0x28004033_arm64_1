package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes.dex */
public final class gf implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f111895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f111896e;

    public gf(com.tencent.mm.ui.widget.dialog.i1 i1Var, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f111895d = i1Var;
        this.f111896e = roundedCornerFrameLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f111895d;
        i1Var.o(null);
        i1Var.o(this.f111896e);
    }
}
