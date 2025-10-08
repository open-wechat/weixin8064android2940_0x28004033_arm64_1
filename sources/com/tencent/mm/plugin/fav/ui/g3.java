package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavImgGalleryUI f95299e;

    public g3(FavImgGalleryUI favImgGalleryUI, Dialog dialog) {
        this.f95299e = favImgGalleryUI;
        this.f95298d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95298d.dismiss();
        FavImgGalleryUI favImgGalleryUI = this.f95299e;
        com.tencent.mm.ui.widget.snackbar.j.b(favImgGalleryUI.getString(R.string.c9u), null, favImgGalleryUI, null, null);
    }
}
