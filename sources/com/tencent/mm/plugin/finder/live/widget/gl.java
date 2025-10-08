package com.tencent.mm.plugin.finder.live.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class gl extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ kl f111902d;

    public gl(kl klVar) {
        this.f111902d = klVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kl klVar = this.f111902d;
        if (klVar.f112341w == 1) {
            klVar.f112331m.setVisibility(0);
        }
    }
}
