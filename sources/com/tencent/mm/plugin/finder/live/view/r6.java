package com.tencent.mm.plugin.finder.live.view;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class r6 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFloatContainer f110258d;

    public r6(FinderLiveFloatContainer finderLiveFloatContainer) {
        this.f110258d = finderLiveFloatContainer;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderLiveFloatContainer finderLiveFloatContainer = this.f110258d;
        ViewGroup.LayoutParams layoutParams = finderLiveFloatContainer.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(((Integer) animatedValue).intValue());
        di5.a onAnimCallback = finderLiveFloatContainer.getOnAnimCallback();
        if (onAnimCallback != null) {
            onAnimCallback.invoke();
        }
        finderLiveFloatContainer.requestLayout();
    }
}
