package com.tencent.mm.plugin.fav.ui.gallery;

import android.view.View;
import vz1.s1;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s1 f95341d;

    /* renamed from: e */
    public final /* synthetic */ FavMediaGalleryUI f95342e;

    public d(FavMediaGalleryUI favMediaGalleryUI, s1 s1Var) {
        this.f95342e = favMediaGalleryUI;
        this.f95341d = s1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavMediaGalleryUI favMediaGalleryUI = this.f95342e;
        View selectedView = favMediaGalleryUI.f95311g.getSelectedView();
        if (selectedView == null || selectedView.getTag() == null || !(selectedView.getTag() instanceof r)) {
            return;
        }
        r rVar = (r) selectedView.getTag();
        s1 s1Var = this.f95341d;
        int i16 = s1Var.field_totalLen > 0 ? ((s1Var.field_offset * 100) / r3) - 1 : 0;
        int i17 = i16 >= 0 ? i16 : 0;
        rVar.f95435d.setProgress(i17);
        rVar.f95436e.setText(i17 + "%");
        if (i17 >= 100 || s1Var.F0()) {
            favMediaGalleryUI.f95312h.notifyDataSetChanged();
        }
    }
}
