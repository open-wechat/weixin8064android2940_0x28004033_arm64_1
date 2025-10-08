package com.tencent.mm.plugin.finder.view;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class vp implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ LiveMarqueeTextView f125207d;

    public vp(LiveMarqueeTextView liveMarqueeTextView) {
        this.f125207d = liveMarqueeTextView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LiveMarqueeTextView liveMarqueeTextView = this.f125207d;
        liveMarqueeTextView.f123723g = fFloatValue;
        liveMarqueeTextView.invalidate();
    }
}
