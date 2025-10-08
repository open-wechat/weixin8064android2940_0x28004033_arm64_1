package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.jg3;

/* loaded from: classes13.dex */
public class p0 implements w80.f2 {

    /* renamed from: d */
    public final /* synthetic */ FavoriteImgDetailUI f95178d;

    public p0(FavoriteImgDetailUI favoriteImgDetailUI) {
        this.f95178d = favoriteImgDetailUI;
    }

    @Override // w80.f2
    public void B(String str, jg3 jg3Var) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var;
        m2.j("MicroMsg.FavoriteImgDetailUI", "onFetchedCodeInfo codeStr: %s", str);
        FavoriteImgDetailUI favoriteImgDetailUI = this.f95178d;
        x0 x0Var = null;
        for (x0 x0Var2 : favoriteImgDetailUI.f95044q.values()) {
            if (str.equals(x0Var2.f95213e)) {
                x0Var = x0Var2;
            }
        }
        if (x0Var == null || (i1Var = x0Var.f95211c) == null || !i1Var.i()) {
            return;
        }
        FavoriteImgDetailUI.O6(favoriteImgDetailUI, x0Var);
    }
}
