package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f95412d;

    /* renamed from: e */
    public final /* synthetic */ FavMediaGalleryUI f95413e;

    public o(FavMediaGalleryUI favMediaGalleryUI, int i16) {
        this.f95413e = favMediaGalleryUI;
        this.f95412d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavMediaGalleryUI favMediaGalleryUI = this.f95413e;
        int i16 = this.f95412d;
        if (i16 != -1) {
            favMediaGalleryUI.f95311g.setSelection(i16);
            favMediaGalleryUI.f95309e = i16;
            return;
        }
        int i17 = favMediaGalleryUI.f95309e;
        if (i17 - 1 >= 0 && i17 - 1 < favMediaGalleryUI.f95313i.size()) {
            int i18 = favMediaGalleryUI.f95309e;
            favMediaGalleryUI.f95313i.size();
            favMediaGalleryUI.f95311g.setSelection(favMediaGalleryUI.f95309e - 1);
            favMediaGalleryUI.f95309e--;
            return;
        }
        if (favMediaGalleryUI.f95313i.size() <= 0) {
            m2.s("MicroMsg.FavMediaGalleryUI", "data list size %d, empty, finish", Integer.valueOf(favMediaGalleryUI.f95313i.size()));
            favMediaGalleryUI.finish();
        } else {
            favMediaGalleryUI.f95313i.size();
            favMediaGalleryUI.f95311g.setSelection(0);
            favMediaGalleryUI.f95309e = 0;
        }
    }
}
