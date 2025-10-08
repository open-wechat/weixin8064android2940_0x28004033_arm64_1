package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;

/* loaded from: classes12.dex */
public class d extends AnimatorListenerAdapter {

    /* renamed from: d */
    public boolean f26007d;

    /* renamed from: e */
    public final /* synthetic */ ActionMenuView f26008e;

    /* renamed from: f */
    public final /* synthetic */ int f26009f;

    /* renamed from: g */
    public final /* synthetic */ boolean f26010g;

    /* renamed from: h */
    public final /* synthetic */ BottomAppBar f26011h;

    public d(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i16, boolean z16) {
        this.f26011h = bottomAppBar;
        this.f26008e = actionMenuView;
        this.f26009f = i16;
        this.f26010g = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f26007d = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f26007d) {
            return;
        }
        int i16 = BottomAppBar.f25991u1;
        this.f26011h.y(this.f26008e, this.f26009f, this.f26010g);
    }
}
