package com.tencent.mm.plugin.finder.live.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class cl extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ kl f111449d;

    /* renamed from: e */
    public final /* synthetic */ float f111450e;

    public cl(kl klVar, float f16) {
        this.f111449d = klVar;
        this.f111450e = f16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kl klVar = this.f111449d;
        klVar.f112325d.setTranslationX(this.f111450e);
        klVar.f112325d.setVisibility(8);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kl klVar = this.f111449d;
        klVar.f112325d.setTranslationX(this.f111450e);
        klVar.f112325d.setVisibility(8);
    }
}
