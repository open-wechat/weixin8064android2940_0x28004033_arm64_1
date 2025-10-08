package com.tencent.mm.ui.chatting.gallery;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public class l7 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189101a;

    public l7(ImageGalleryUI imageGalleryUI) {
        this.f189101a = imageGalleryUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) throws Exception {
        ImageGalleryUI imageGalleryUI = this.f189101a;
        if (imageGalleryUI.f188628d4) {
            return;
        }
        imageGalleryUI.a8();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
