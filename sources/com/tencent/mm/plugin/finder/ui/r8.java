package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class r8 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f122041d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveShareProductUI f122042e;

    public r8(com.tencent.mm.ui.widget.dialog.i1 i1Var, FinderLiveShareProductUI finderLiveShareProductUI) {
        this.f122041d = i1Var;
        this.f122042e = finderLiveShareProductUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        this.f122041d.o(null);
        g4Var.clear();
        FinderLiveShareProductUI finderLiveShareProductUI = this.f122042e;
        g4Var.j(0, finderLiveShareProductUI.getContext().getResources().getString(R.string.lel), R.raw.finder_icons_filled_share, finderLiveShareProductUI.getContext().getResources().getColor(R.color.m), false);
    }
}
