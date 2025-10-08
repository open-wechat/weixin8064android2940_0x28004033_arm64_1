package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class i3 implements com.tencent.mm.ui.tools.j4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavImgGalleryUI f95511a;

    public i3(FavImgGalleryUI favImgGalleryUI) {
        this.f95511a = favImgGalleryUI;
    }

    @Override // com.tencent.mm.ui.tools.j4
    public void a() {
        FavImgGalleryUI favImgGalleryUI = this.f95511a;
        if (favImgGalleryUI.f94823r.f95921d == 1 || favImgGalleryUI.isFinishing() || favImgGalleryUI.activityHasDestroyed()) {
            return;
        }
        nt0.i2 i2VarC = nt0.k2.d().c("basescanui@datacenter", true);
        i2VarC.i("key_basescanui_screen_position", Boolean.TRUE);
        i2VarC.i("key_basescanui_screen_x", Float.valueOf(favImgGalleryUI.f94814f.getXDown()));
        i2VarC.i("key_basescanui_screen_y", Float.valueOf(favImgGalleryUI.f94814f.getYDown()));
        int i16 = favImgGalleryUI.f94823r.f95921d;
        if (i16 == 0 || i16 == 2) {
            favImgGalleryUI.L6(com.tencent.mm.plugin.scanner.j1.c());
        } else {
            favImgGalleryUI.L6(false);
        }
    }
}
