package com.tencent.mm.plugin.finder.ui;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes3.dex */
public final class e7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ MultiTouchImageView f121415d;

    /* renamed from: e */
    public final /* synthetic */ FinderImagePreviewUI f121416e;

    public e7(MultiTouchImageView multiTouchImageView, FinderImagePreviewUI finderImagePreviewUI) {
        this.f121415d = multiTouchImageView;
        this.f121416e = finderImagePreviewUI;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        FinderImagePreviewUI finderImagePreviewUI = this.f121416e;
        float f16 = 1 - fFloatValue;
        float f17 = finderImagePreviewUI.B * f16;
        MultiTouchImageView multiTouchImageView = this.f121415d;
        multiTouchImageView.setTranslationX(f17);
        multiTouchImageView.setTranslationY(finderImagePreviewUI.C * f16);
        multiTouchImageView.setScaleX((finderImagePreviewUI.f120916z * f16) + fFloatValue);
        multiTouchImageView.setScaleY((f16 * finderImagePreviewUI.A) + fFloatValue);
    }
}
