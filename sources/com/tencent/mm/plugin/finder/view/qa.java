package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class qa implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ FinderHomeTabRedDotTipsBubbleView f124832d;

    public qa(FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView) {
        this.f124832d = finderHomeTabRedDotTipsBubbleView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f124832d.setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
