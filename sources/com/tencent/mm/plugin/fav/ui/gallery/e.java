package com.tencent.mm.plugin.fav.ui.gallery;

import android.app.Dialog;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f95345d;

    public e(FavMediaGalleryUI favMediaGalleryUI, Dialog dialog) {
        this.f95345d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95345d.dismiss();
    }
}
