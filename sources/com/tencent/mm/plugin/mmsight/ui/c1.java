package com.tencent.mm.plugin.mmsight.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public class c1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f140502d;

    public c1(a2 a2Var) {
        this.f140502d = a2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        a2 a2Var = this.f140502d;
        a2Var.f140484q.setVisibility(8);
        a2Var.f140484q.setAlpha(1.0f);
    }
}
