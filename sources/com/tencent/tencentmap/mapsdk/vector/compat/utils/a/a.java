package com.tencent.tencentmap.mapsdk.vector.compat.utils.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator;

/* loaded from: classes11.dex */
public class a extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MarkerTranslateAnimator f201993a;

    public a(MarkerTranslateAnimator markerTranslateAnimator) {
        this.f201993a = markerTranslateAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z16) {
        if (this.f201993a.f202034r == null || this.f201993a.f202025i != this.f201993a.f202021e.length - 1) {
            return;
        }
        this.f201993a.f202034r.onInterpolatePoint(this.f201993a.f202024h, this.f201993a.f202025i, MarkerTranslateAnimator.MarkerTranslateStatusListener.AnimationStatus.AnimationComplete);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator, boolean z16) {
    }
}
