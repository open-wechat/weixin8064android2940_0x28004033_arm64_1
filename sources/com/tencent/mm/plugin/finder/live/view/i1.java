package com.tencent.mm.plugin.finder.live.view;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class i1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f110004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAnchorDataPanelView f110005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f110006f;

    public i1(int i16, FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelView, int i17) {
        this.f110004d = i16;
        this.f110005e = finderLiveAnchorDataPanelView;
        this.f110006f = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        int animatedFraction = (int) (it.getAnimatedFraction() * this.f110004d);
        FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelView = this.f110005e;
        finderLiveAnchorDataPanelView.getLayoutParams().height = this.f110006f + animatedFraction;
        finderLiveAnchorDataPanelView.requestLayout();
    }
}
