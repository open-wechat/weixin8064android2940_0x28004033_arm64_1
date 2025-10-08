package com.tencent.mm.ui.chatting.gallery;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public class s6 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189325a;

    public s6(ImageGalleryUI imageGalleryUI) {
        this.f189325a = imageGalleryUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f189325a;
        imageGalleryUI.K7();
        if (imageGalleryUI.f188703x1.getVisibility() != 0) {
            return;
        }
        imageGalleryUI.c8();
        imageGalleryUI.e9(false);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
