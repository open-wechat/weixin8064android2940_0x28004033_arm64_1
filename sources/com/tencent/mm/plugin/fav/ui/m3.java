package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;

/* loaded from: classes13.dex */
public class m3 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavImgGalleryUI f95594d;

    public m3(FavImgGalleryUI favImgGalleryUI) {
        this.f95594d = favImgGalleryUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        FavImgGalleryUI favImgGalleryUI = this.f95594d;
        favImgGalleryUI.f94817i = null;
        ((ScanCodeSheetItemLogic) favImgGalleryUI.f94824s).n();
    }
}
