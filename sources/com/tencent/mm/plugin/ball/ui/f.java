package com.tencent.mm.plugin.ball.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public class f extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ g f87872d;

    public f(g gVar) {
        this.f87872d = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.f87872d.f87875b.m(131072);
    }
}
