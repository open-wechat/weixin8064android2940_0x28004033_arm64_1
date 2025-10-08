package com.tencent.mm.plugin.fav.ui;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public class wb implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f95856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xb f95857e;

    public wb(xb xbVar, int i16) {
        this.f95857e = xbVar;
        this.f95856d = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        xb xbVar = this.f95857e;
        if (fFloatValue <= 0.1f) {
            xbVar.f95924g.setAlpha(10.0f * fFloatValue);
        } else if (fFloatValue >= 0.9f) {
            xbVar.f95924g.setAlpha((1.0f - fFloatValue) * 10.0f);
        }
        xbVar.f95924g.setTranslationY(fFloatValue * (this.f95856d - r0.getHeight()));
    }
}
