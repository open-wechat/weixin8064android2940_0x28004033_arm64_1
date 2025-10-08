package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes3.dex */
public final class jo implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f107101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f107102e;

    public jo(com.tencent.mm.ui.widget.dialog.i1 i1Var, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f107101d = i1Var;
        this.f107102e = roundedCornerFrameLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f107101d;
        i1Var.o(null);
        i1Var.o(this.f107102e);
    }
}
