package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class u0 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f95196d;

    /* renamed from: e */
    public final /* synthetic */ x0 f95197e;

    /* renamed from: f */
    public final /* synthetic */ FavoriteImgDetailUI f95198f;

    public u0(FavoriteImgDetailUI favoriteImgDetailUI, com.tencent.mm.ui.widget.dialog.i1 i1Var, x0 x0Var) {
        this.f95198f = favoriteImgDetailUI;
        this.f95196d = i1Var;
        this.f95197e = x0Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f95196d;
        i1Var.o(null);
        FavoriteImgDetailUI favoriteImgDetailUI = this.f95198f;
        if (favoriteImgDetailUI.f95046s) {
            if (favoriteImgDetailUI.f95043p.y0()) {
                g4Var.f(2, favoriteImgDetailUI.getContext().getString(R.string.ccw));
            }
            if (favoriteImgDetailUI.f95043p.D0()) {
                g4Var.f(1, favoriteImgDetailUI.getContext().getString(R.string.cbx));
            }
            g4Var.f(3, favoriteImgDetailUI.getContext().getString(R.string.ccr));
            x0 x0Var = this.f95197e;
            if (x8.K0(x0Var.f95213e)) {
                return;
            }
            favoriteImgDetailUI.getClass();
            e0 e0Var = new e0(favoriteImgDetailUI, x0Var);
            m2.j("MicroMsg.FavoriteImgDetailUI", "fetchCodeInfo code: %s, hasGet: %b", x0Var.f95213e, Boolean.valueOf(x0Var.f95217i));
            if (!x0Var.f95217i) {
                x0Var.f95217i = true;
                ((ScanCodeSheetItemLogic) favoriteImgDetailUI.f95047t).h(x0Var.f95214f, x0Var.f95213e);
            }
            i1Var.o(((ScanCodeSheetItemLogic) favoriteImgDetailUI.f95047t).b(e0Var, x0Var.f95214f, x0Var.f95213e, 4));
        }
    }
}
