package com.tencent.mm.plugin.fav.ui;

import android.view.View;

/* loaded from: classes13.dex */
public class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vz1.s1 f95247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavImgGalleryUI f95248e;

    public f3(FavImgGalleryUI favImgGalleryUI, vz1.s1 s1Var) {
        this.f95248e = favImgGalleryUI;
        this.f95247d = s1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavImgGalleryUI favImgGalleryUI = this.f95248e;
        View selectedView = favImgGalleryUI.f94814f.getSelectedView();
        if (selectedView == null) {
            return;
        }
        t3 t3Var = (t3) selectedView.getTag();
        vz1.s1 s1Var = this.f95247d;
        int i16 = s1Var.field_totalLen > 0 ? ((s1Var.field_offset * 100) / r3) - 1 : 0;
        int i17 = i16 >= 0 ? i16 : 0;
        t3Var.f95773d.setProgress(i17);
        t3Var.f95774e.setText(i17 + "%");
        if (i17 >= 100 || s1Var.F0()) {
            favImgGalleryUI.f94815g.notifyDataSetChanged();
        }
    }
}
