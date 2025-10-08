package com.tencent.mm.plugin.finder.live.widget;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class tx implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveTaskBannerViewNew f113245d;

    public tx(FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew) {
        this.f113245d = finderLiveTaskBannerViewNew;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        View view = this.f113245d.f111177d;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = iIntValue;
        view.setLayoutParams(layoutParams);
    }
}
