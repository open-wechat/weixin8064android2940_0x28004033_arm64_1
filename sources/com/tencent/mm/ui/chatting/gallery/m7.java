package com.tencent.mm.ui.chatting.gallery;

import android.view.Display;

/* loaded from: classes3.dex */
public class m7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f189134d;

    /* renamed from: e */
    public final /* synthetic */ ImageGalleryUI f189135e;

    public m7(ImageGalleryUI imageGalleryUI, int i16) {
        this.f189135e = imageGalleryUI;
        this.f189134d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageGalleryUI imageGalleryUI = this.f189135e;
        if (imageGalleryUI.f188697w) {
            return;
        }
        int i16 = this.f189134d;
        if (i16 >= 100) {
            i16 = 99;
        }
        ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        imageGalleryUI.W8(imageGalleryUI.M, 8);
        Display display = imageGalleryUI.getContentView().getDisplay();
        if (display != null && display.getRotation() != 0 && display.getRotation() != 2 && imageGalleryUI.N.getVisibility() != 0 && imageGalleryUI.Q.getVisibility() != 0) {
            ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        }
        ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        imageGalleryUI.W8(imageGalleryUI.Q, 0);
        imageGalleryUI.P.setText(i16 + "%");
        t2.c(imageGalleryUI.Y2, new ImageGalleryUI$$y(), Integer.valueOf(i16), Boolean.FALSE);
    }
}
