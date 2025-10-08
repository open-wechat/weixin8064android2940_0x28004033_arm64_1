package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes12.dex */
public class g extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ BottomAppBar f26014d;

    public g(BottomAppBar bottomAppBar) {
        this.f26014d = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        BottomAppBar bottomAppBar = this.f26014d;
        BottomAppBar.r(bottomAppBar, bottomAppBar.f25997s1);
        bottomAppBar.w(bottomAppBar.f25995q1, bottomAppBar.f25997s1);
    }
}
