package com.tencent.mm.plugin.luckymoney.story;

import android.animation.ValueAnimator;
import java.util.Objects;

/* loaded from: classes10.dex */
public class z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public int f137246d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137247e;

    public z(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137247e = envelopeAppBarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Objects.toString(valueAnimator.getAnimatedValue());
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int i16 = iIntValue - this.f137246d;
        this.f137246d = iIntValue;
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137247e;
        float f16 = (r2 - iIntValue) / (envelopeAppBarLayout.f137087q1 * 1.0f);
        int i17 = envelopeAppBarLayout.D1;
        envelopeAppBarLayout.offsetTopAndBottom(i16);
        if (i16 > 0) {
            envelopeAppBarLayout.R.offsetTopAndBottom((int) (i16 * 0.123f));
        } else {
            envelopeAppBarLayout.f137103y.setAlpha(f16);
        }
    }
}
