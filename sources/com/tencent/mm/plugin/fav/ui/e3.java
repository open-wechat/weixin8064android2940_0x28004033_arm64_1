package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class e3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f95230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavImgGalleryUI f95231e;

    public e3(FavImgGalleryUI favImgGalleryUI, int i16) {
        this.f95231e = favImgGalleryUI;
        this.f95230d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavImgGalleryUI favImgGalleryUI = this.f95231e;
        int i16 = this.f95230d;
        if (i16 != -1) {
            favImgGalleryUI.f94814f.setSelection(i16);
            favImgGalleryUI.f94813e = i16;
            return;
        }
        int i17 = favImgGalleryUI.f94813e;
        if (i17 - 1 >= 0 && i17 - 1 < favImgGalleryUI.f94816h.size()) {
            int i18 = favImgGalleryUI.f94813e;
            favImgGalleryUI.f94816h.size();
            favImgGalleryUI.f94814f.setSelection(favImgGalleryUI.f94813e - 1);
            favImgGalleryUI.f94813e--;
            return;
        }
        if (favImgGalleryUI.f94816h.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavImgGalleryUI", "data list size %d, empty, finish", Integer.valueOf(favImgGalleryUI.f94816h.size()));
            favImgGalleryUI.finish();
        } else {
            favImgGalleryUI.f94816h.size();
            favImgGalleryUI.f94814f.setSelection(0);
            favImgGalleryUI.f94813e = 0;
        }
    }
}
