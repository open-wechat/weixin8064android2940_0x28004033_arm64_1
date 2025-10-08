package com.tencent.mm.plugin.fav.ui.gallery;

import android.app.Dialog;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95355d;

    public f(FavMediaGalleryUI favMediaGalleryUI, Dialog dialog) {
        this.f95355d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95355d.dismiss();
    }
}
