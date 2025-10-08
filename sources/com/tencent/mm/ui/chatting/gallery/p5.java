package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class p5 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189246d;

    public p5(ImageGalleryUI imageGalleryUI) {
        this.f189246d = imageGalleryUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        HashMap map;
        ImageGalleryUI imageGalleryUI = this.f189246d;
        imageGalleryUI.f188638g2 = null;
        ((ScanCodeSheetItemLogic) imageGalleryUI.T2).n();
        zx4.f fVar = imageGalleryUI.U2.f448071c;
        if (fVar != null && (map = fVar.f448060h) != null) {
        }
        ((qn3.o) imageGalleryUI.f188657l3).f338257a.clear();
        zx4.y0 y0Var = imageGalleryUI.f188646i2;
        y0Var.f448152b = null;
        y0Var.f448153c = null;
        imageGalleryUI.s8(false);
    }
}
