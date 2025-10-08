package com.tencent.mm.plugin.appbrand.page;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public class j9 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f81690d;

    public j9(p9 p9Var) {
        this.f81690d = p9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f81690d.getView().setScrollY(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
