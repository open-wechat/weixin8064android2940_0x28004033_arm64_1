package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes3.dex */
public class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ View f75980d;

    public l(n nVar, View view) {
        this.f75980d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        View view = this.f75980d;
        view.getLayoutParams().width = num.intValue();
        view.requestLayout();
    }
}
