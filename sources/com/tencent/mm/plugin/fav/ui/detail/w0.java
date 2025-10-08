package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;

/* loaded from: classes13.dex */
public class w0 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ x0 f95205d;

    /* renamed from: e */
    public final /* synthetic */ FavoriteImgDetailUI f95206e;

    public w0(FavoriteImgDetailUI favoriteImgDetailUI, x0 x0Var) {
        this.f95206e = favoriteImgDetailUI;
        this.f95205d = x0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        int i16 = FavoriteImgDetailUI.f95040x;
        FavoriteImgDetailUI favoriteImgDetailUI = this.f95206e;
        favoriteImgDetailUI.getClass();
        x0 x0Var = this.f95205d;
        x0Var.f95212d = false;
        x0Var.f95217i = false;
        x0Var.f95213e = null;
        x0Var.f95214f = 0;
        x0Var.f95215g = 0;
        x0Var.f95216h = "";
        ((ScanCodeSheetItemLogic) favoriteImgDetailUI.f95047t).n();
    }
}
