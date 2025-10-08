package com.tencent.mm.plugin.ball.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public class i extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ j f87882d;

    public i(j jVar) {
        this.f87882d = jVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.f87882d.f87885a.m(131072);
    }
}
