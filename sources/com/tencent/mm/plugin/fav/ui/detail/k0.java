package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class k0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f95154d;

    public k0(o0 o0Var) {
        this.f95154d = o0Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        o0 o0Var = this.f95154d;
        FavoriteImgDetailUI favoriteImgDetailUI = o0Var.f95175e;
        if (favoriteImgDetailUI.f95046s) {
            g4Var.f(2, favoriteImgDetailUI.getString(R.string.ccw));
        }
        g4Var.f(3, o0Var.f95175e.getString(R.string.ccl));
        g4Var.f(0, o0Var.f95175e.getString(R.string.f47136ca4));
        g4Var.f(1, o0Var.f95175e.getContext().getString(R.string.f46338t0));
    }
}
