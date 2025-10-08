package com.tencent.mm.plugin.luckymoney.story;

import android.animation.ValueAnimator;

/* loaded from: classes12.dex */
public class j0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeStoryBehavior f137196d;

    public j0(EnvelopeStoryBehavior envelopeStoryBehavior) {
        this.f137196d = envelopeStoryBehavior;
        envelopeStoryBehavior.w();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        EnvelopeStoryBehavior envelopeStoryBehavior = this.f137196d;
        envelopeStoryBehavior.z(iIntValue);
        com.google.android.material.appbar.g gVar = envelopeStoryBehavior.H;
        if (gVar != null) {
            gVar.a(envelopeStoryBehavior.f137109x, iIntValue);
        }
    }
}
