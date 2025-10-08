package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class je implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ ze f101196d;

    /* renamed from: e */
    public final /* synthetic */ boolean f101197e;

    public je(ze zeVar, boolean z16) {
        this.f101196d = zeVar;
        this.f101197e = z16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        ze zeVar = this.f101196d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = zeVar.f105405q1;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        boolean z16 = this.f101197e;
        g4Var.j(z16 ? 0 : 2, "\u53d1\u9001\u7ed9\u670b\u53cb", R.raw.finder_icons_filled_share, zeVar.getContext().getResources().getColor(R.color.m), false);
        g4Var.j(z16 ? 1 : 3, "\u5206\u4eab\u5230\u670b\u53cb\u5708", R.raw.bottomsheet_icon_moment, 0, false);
    }
}
