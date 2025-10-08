package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes2.dex */
public final class aq extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ LiveMarqueeTextView f123831d;

    public aq(LiveMarqueeTextView liveMarqueeTextView) {
        this.f123831d = liveMarqueeTextView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        LiveMarqueeTextView liveMarqueeTextView = this.f123831d;
        com.tencent.mm.sdk.platformtools.m2.j(liveMarqueeTextView.f123727n, "startContinuousScroll onAnimationEnd currentIndex: " + liveMarqueeTextView.f123721e, null);
        liveMarqueeTextView.postDelayed(new zp(liveMarqueeTextView), liveMarqueeTextView.f123733t);
    }
}
