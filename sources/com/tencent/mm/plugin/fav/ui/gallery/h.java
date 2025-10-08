package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.ui.tools.j4;

/* loaded from: classes13.dex */
public class h implements j4 {

    /* renamed from: a */
    public final /* synthetic */ FavMediaGalleryUI f95372a;

    public h(FavMediaGalleryUI favMediaGalleryUI) {
        this.f95372a = favMediaGalleryUI;
    }

    @Override // com.tencent.mm.ui.tools.j4
    public void a() {
        FavMediaGalleryUI favMediaGalleryUI = this.f95372a;
        if (favMediaGalleryUI.isFinishing() || favMediaGalleryUI.activityHasDestroyed()) {
            return;
        }
        int i16 = FavMediaGalleryUI.D;
        if (!favMediaGalleryUI.L6()) {
            favMediaGalleryUI.M6(false);
            return;
        }
        int i17 = favMediaGalleryUI.f95323v.f95921d;
        if (i17 == 1) {
            return;
        }
        if (i17 == 0 || i17 == 2) {
            favMediaGalleryUI.M6(com.tencent.mm.plugin.scanner.j1.c());
        } else {
            favMediaGalleryUI.M6(false);
        }
    }
}
