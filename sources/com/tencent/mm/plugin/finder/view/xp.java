package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes2.dex */
public final class xp extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ LiveMarqueeTextView f125350d;

    public xp(LiveMarqueeTextView liveMarqueeTextView) {
        this.f125350d = liveMarqueeTextView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        LiveMarqueeTextView liveMarqueeTextView = this.f125350d;
        long j16 = liveMarqueeTextView.f123734u == 1 ? liveMarqueeTextView.f123732s : liveMarqueeTextView.f123733t;
        com.tencent.mm.sdk.platformtools.m2.j(liveMarqueeTextView.f123727n, "showNextText timeInterval: " + j16, null);
        liveMarqueeTextView.f123734u = liveMarqueeTextView.f123734u + 1;
        liveMarqueeTextView.f123723g = 0.0f;
        liveMarqueeTextView.postDelayed(new wp(liveMarqueeTextView), j16);
    }
}
