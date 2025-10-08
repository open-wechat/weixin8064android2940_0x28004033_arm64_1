package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.Animator;

/* loaded from: classes3.dex */
public class f5 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ h5 f174395d;

    public f5(h5 h5Var) {
        this.f174395d = h5Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f174395d.f174335r = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        h5 h5Var = this.f174395d;
        h5Var.f174335r = false;
        y4 y4Var = h5Var.f174336s;
        if (y4Var != null) {
            y4Var.onAnimationEnd();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        h5 h5Var = this.f174395d;
        h5Var.f174335r = true;
        y4 y4Var = h5Var.f174336s;
        if (y4Var != null) {
            y4Var.onAnimationStart();
        }
    }
}
