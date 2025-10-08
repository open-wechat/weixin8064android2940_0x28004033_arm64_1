package com.tencent.mm.ui.chatting.gallery;

import android.widget.GridView;

/* loaded from: classes4.dex */
public class p1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageGalleryGridUI f189241d;

    public p1(ImageGalleryGridUI imageGalleryGridUI) {
        this.f189241d = imageGalleryGridUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageGalleryGridUI imageGalleryGridUI = this.f189241d;
        GridView gridView = imageGalleryGridUI.f188599i;
        if (gridView == null || gridView.getVisibility() == 0) {
            return;
        }
        imageGalleryGridUI.f188599i.setVisibility(0);
    }
}
