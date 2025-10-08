package com.tencent.mm.plugin.appbrand.page;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public class b0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f81371d;

    public b0(AppBrandMenuHeader appBrandMenuHeader, ViewGroup viewGroup) {
        this.f81371d = viewGroup;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f81371d.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
