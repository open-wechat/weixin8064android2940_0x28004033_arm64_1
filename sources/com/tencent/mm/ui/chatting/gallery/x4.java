package com.tencent.mm.ui.chatting.gallery;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class x4 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ ImageGalleryUI f189521d;

    public x4(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var) {
        this.f189521d = imageGalleryUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        tw4.f0 f0Var;
        ImageGalleryUI imageGalleryUI = this.f189521d;
        imageGalleryUI.f188665o.getViewTreeObserver().removeOnPreDrawListener(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[handleAnimation] -> onPreDraw, isBackFromGrid:" + imageGalleryUI.f188691u2, null);
        imageGalleryUI.R1 = imageGalleryUI.f188665o.getWidth();
        imageGalleryUI.S1 = imageGalleryUI.f188665o.getHeight();
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var == null) {
            return true;
        }
        if (n0Var.w().X2()) {
            imageGalleryUI.S1 = (int) ((imageGalleryUI.R1 / imageGalleryUI.Y1) * imageGalleryUI.Z1);
        }
        if (imageGalleryUI.f188641h.w().L2() && (f0Var = (tw4.f0) imageGalleryUI.B7(imageGalleryUI.f188641h, imageGalleryUI.f188665o)) != null) {
            int imageWidth = (int) ((imageGalleryUI.R1 / f0Var.getImageWidth()) * f0Var.getImageHeight());
            imageGalleryUI.S1 = imageWidth;
            if (imageWidth > imageGalleryUI.f188665o.getHeight()) {
                imageGalleryUI.S1 = imageGalleryUI.f188665o.getHeight();
            }
        }
        com.tencent.mm.ui.tools.n3 n3Var = imageGalleryUI.f188626d2;
        int i16 = imageGalleryUI.R1;
        int i17 = imageGalleryUI.S1;
        n3Var.f197277f = i16;
        n3Var.f197278g = i17;
        if (!imageGalleryUI.f188691u2) {
            n3Var.c(imageGalleryUI.f188665o, imageGalleryUI.O1, new w4(this));
        }
        imageGalleryUI.f188665o.setGalleryScaleListener(new y4(imageGalleryUI));
        return true;
    }
}
