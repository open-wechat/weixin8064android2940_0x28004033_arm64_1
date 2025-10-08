package com.tencent.mm.plugin.appbrand;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;

/* loaded from: classes8.dex */
public final class yb extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f86909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cc f86910e;

    public yb(ObjectAnimator objectAnimator, cc ccVar) {
        this.f86909d = objectAnimator;
        this.f86910e = ccVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        this.f86909d.cancel();
        this.f86910e.f72751g = false;
    }
}
