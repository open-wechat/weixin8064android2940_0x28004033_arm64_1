package com.tencent.mm.ui.tools;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes3.dex */
public class y2 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3 f197523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f197524e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n3 f197525f;

    public y2(n3 n3Var, i3 i3Var, View view) {
        this.f197525f = n3Var;
        this.f197523d = i3Var;
        this.f197524e = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        n3 n3Var = this.f197525f;
        n3Var.getClass();
        n3Var.f197296y = 3;
        i3 i3Var = this.f197523d;
        if (i3Var != null) {
            i3Var.a();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        i3 i3Var = this.f197523d;
        if (i3Var != null) {
            i3Var.onAnimationEnd();
        }
        n3 n3Var = this.f197525f;
        n3Var.getClass();
        n3Var.f197296y = 3;
        View view = this.f197524e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewAnimation", "pennqin, gallery animation result, sx %s, sy %s, tx %s, ty %s.", Float.valueOf(view.getScaleX()), Float.valueOf(view.getScaleY()), Float.valueOf(view.getTranslationX()), Float.valueOf(view.getTranslationY()));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        i3 i3Var = this.f197523d;
        if (i3Var != null) {
            i3Var.onAnimationStart();
        }
        n3 n3Var = this.f197525f;
        n3Var.getClass();
        n3Var.f197296y = 2;
    }
}
