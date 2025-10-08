package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class t extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f110282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f110283e;

    public t(float f16, float f17) {
        this.f110282d = f16;
        this.f110283e = f17;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationCancel(animation);
        k0.Companion.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(k0.TAG, "onAnimationCancel fromAlpha:" + this.f110282d + " toAlpha:" + this.f110283e + " onAnimationEnd", null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        k0.Companion.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(k0.TAG, "onPluginAlphaModify fromAlpha:" + this.f110282d + " toAlpha:" + this.f110283e + " onAnimationEnd", null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        k0.Companion.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(k0.TAG, "onPluginAlphaModify fromAlpha:" + this.f110282d + " toAlpha:" + this.f110283e + " onAnimationStart", null);
    }
}
