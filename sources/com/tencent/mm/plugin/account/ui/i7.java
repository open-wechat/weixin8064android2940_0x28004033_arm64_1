package com.tencent.mm.plugin.account.ui;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class i7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f69599d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f69600e;

    public i7(ViewGroup.LayoutParams layoutParams, View view) {
        this.f69599d = layoutParams;
        this.f69600e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = this.f69599d;
        layoutParams.height = iIntValue;
        View view = this.f69600e;
        view.setLayoutParams(layoutParams);
        view.requestLayout();
    }
}
