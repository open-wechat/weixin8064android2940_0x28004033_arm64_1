package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import wq4.d24;

/* loaded from: classes.dex */
public final class s8 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShareProductUI f122063d;

    /* renamed from: e */
    public final /* synthetic */ d24 f122064e;

    public s8(FinderLiveShareProductUI finderLiveShareProductUI, d24 d24Var) {
        this.f122063d = finderLiveShareProductUI;
        this.f122064e = d24Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        FinderLiveShareProductUI finderLiveShareProductUI = this.f122063d;
        g4Var.j(1, finderLiveShareProductUI.getContext().getResources().getString(R.string.loo), R.raw.icons_outlined_qr_code, finderLiveShareProductUI.getContext().getResources().getColor(R.color.f3), false);
        d24 d24Var = this.f122064e;
        if (d24Var.getBoolean(10)) {
            g4Var.j(2, finderLiveShareProductUI.getContext().getResources().getString(R.string.leg), R.raw.icons_outlined_link, finderLiveShareProductUI.getContext().getResources().getColor(R.color.f3), false);
        }
        if (d24Var.getBoolean(11)) {
            g4Var.j(3, finderLiveShareProductUI.getContext().getResources().getString(R.string.lon), R.raw.icons_outlined_exclamation_mark_triangle, finderLiveShareProductUI.getContext().getResources().getColor(R.color.f3), false);
        }
    }
}
