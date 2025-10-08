package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class is extends z22.z {

    /* renamed from: d */
    public final /* synthetic */ ks f107025d;

    public is(ks ksVar) {
        this.f107025d = ksVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f107025d.m();
    }
}
