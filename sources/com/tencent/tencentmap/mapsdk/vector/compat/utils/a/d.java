package com.tencent.tencentmap.mapsdk.vector.compat.utils.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator;

/* loaded from: classes11.dex */
public class d extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MarkerTranslateAnimator f202001a;

    public d(MarkerTranslateAnimator markerTranslateAnimator) {
        this.f202001a = markerTranslateAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z16) {
        if (this.f202001a.f202034r == null || this.f202001a.f202025i != this.f202001a.f202021e.length - 1) {
            return;
        }
        this.f202001a.f202034r.onInterpolateRotation(this.f202001a.f202030n, MarkerTranslateAnimator.MarkerTranslateStatusListener.AnimationStatus.AnimationComplete);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator, boolean z16) {
    }
}
