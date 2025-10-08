package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes12.dex */
public class a extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ BottomAppBar f26004d;

    public a(BottomAppBar bottomAppBar) {
        this.f26004d = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f26004d.f25992l1 = null;
    }
}
