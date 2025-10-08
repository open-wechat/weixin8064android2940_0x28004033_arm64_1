package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes3.dex */
public final class yg implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f105290d;

    public yg(RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f105290d = roundedCornerFrameLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = ah.f100398b;
        if (i1Var != null) {
            i1Var.o(null);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = ah.f100398b;
        if (i1Var2 != null) {
            i1Var2.o(this.f105290d);
        }
    }
}
