package com.tencent.mm.plugin.subapp.ui.gallery;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f162479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f162480e;

    public f(j jVar, int i16) {
        this.f162480e = jVar;
        this.f162479d = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        j jVar = this.f162480e;
        if (fFloatValue <= 0.1f) {
            jVar.f162489h.setAlpha(10.0f * fFloatValue);
        } else if (fFloatValue >= 0.9f) {
            jVar.f162489h.setAlpha((1.0f - fFloatValue) * 10.0f);
        }
        jVar.f162489h.setTranslationY(fFloatValue * (this.f162479d - r0.getHeight()));
    }
}
