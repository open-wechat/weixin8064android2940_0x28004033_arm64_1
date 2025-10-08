package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.Animator;

/* loaded from: classes3.dex */
public class i5 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ j5 f174436d;

    public i5(j5 j5Var) {
        this.f174436d = j5Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f174436d.f174335r = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        j5 j5Var = this.f174436d;
        j5Var.f174335r = false;
        y4 y4Var = j5Var.f174336s;
        if (y4Var != null) {
            y4Var.onAnimationEnd();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        j5 j5Var = this.f174436d;
        j5Var.f174335r = true;
        y4 y4Var = j5Var.f174336s;
        if (y4Var != null) {
            y4Var.onAnimationStart();
        }
    }
}
