package com.tencent.mm.ui.chatting.gallery;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public class u4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f189386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189387e;

    public u4(ImageGalleryUI imageGalleryUI, int i16) {
        this.f189387e = imageGalleryUI;
        this.f189386d = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ImageGalleryUI imageGalleryUI = this.f189387e;
        if (fFloatValue <= 0.1f) {
            imageGalleryUI.K2.setAlpha(10.0f * fFloatValue);
        } else if (fFloatValue >= 0.9f) {
            imageGalleryUI.K2.setAlpha((1.0f - fFloatValue) * 10.0f);
        }
        imageGalleryUI.K2.setTranslationY(fFloatValue * (this.f189386d - r0.getHeight()));
    }
}
