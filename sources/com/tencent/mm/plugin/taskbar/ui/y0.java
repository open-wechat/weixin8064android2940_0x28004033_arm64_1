package com.tencent.mm.plugin.taskbar.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public class y0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f162846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f162847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f162848f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f162849g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f162850h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d1 f162851i;

    public y0(d1 d1Var, h3 h3Var, int i16, View view, int i17, ViewPropertyAnimator viewPropertyAnimator) {
        this.f162851i = d1Var;
        this.f162846d = h3Var;
        this.f162847e = i16;
        this.f162848f = view;
        this.f162849g = i17;
        this.f162850h = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i16 = this.f162847e;
        View view = this.f162848f;
        if (i16 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f162849g != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f162850h.setListener(null);
        d1 d1Var = this.f162851i;
        h3 h3Var = this.f162846d;
        d1Var.x(h3Var);
        d1Var.f162693p.remove(h3Var);
        d1Var.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f162851i.A(this.f162846d);
    }
}
