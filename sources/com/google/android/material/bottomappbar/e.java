package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes12.dex */
public class e extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ BottomAppBar f26012d;

    public e(BottomAppBar bottomAppBar) {
        this.f26012d = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f26012d.f26000y0 = null;
    }
}
