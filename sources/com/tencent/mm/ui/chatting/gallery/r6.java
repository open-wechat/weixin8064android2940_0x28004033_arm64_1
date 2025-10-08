package com.tencent.mm.ui.chatting.gallery;

import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public class r6 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189301d;

    public r6(ImageGalleryUI imageGalleryUI) {
        this.f189301d = imageGalleryUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f189301d;
        imageGalleryUI.K7();
        imageGalleryUI.f188694v1.getViewTreeObserver().removeOnPreDrawListener(this);
        imageGalleryUI.K7();
        int width = imageGalleryUI.f188694v1.getWidth();
        imageGalleryUI.K7();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageGalleryUI.f188698w1.getLayoutParams();
        layoutParams.width = width;
        imageGalleryUI.K7();
        imageGalleryUI.f188698w1.setLayoutParams(layoutParams);
        imageGalleryUI.K7();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageGalleryUI.f188703x1.getLayoutParams();
        layoutParams2.width = width;
        imageGalleryUI.K7();
        imageGalleryUI.f188703x1.setLayoutParams(layoutParams2);
        return true;
    }
}
