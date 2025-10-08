package com.tencent.mm.plugin.appbrand.page;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public class na implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pa f81819d;

    public na(pa paVar) {
        this.f81819d = paVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f81819d.getContentView().setScrollY(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
