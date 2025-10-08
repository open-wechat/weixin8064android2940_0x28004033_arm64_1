package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.Animator;

/* loaded from: classes3.dex */
public class d5 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ e5 f174370d;

    public d5(e5 e5Var) {
        this.f174370d = e5Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f174370d.f174335r = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        e5 e5Var = this.f174370d;
        e5Var.f174335r = false;
        y4 y4Var = e5Var.f174336s;
        if (y4Var != null) {
            y4Var.onAnimationEnd();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        e5 e5Var = this.f174370d;
        e5Var.f174335r = true;
        y4 y4Var = e5Var.f174336s;
        if (y4Var != null) {
            y4Var.onAnimationStart();
        }
    }
}
