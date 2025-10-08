package com.tencent.mm.xcompat.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes14.dex */
public class l extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f201183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f201184e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f201185f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f201186g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f201187h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q f201188i;

    public l(q qVar, y1 y1Var, int i16, View view, int i17, ViewPropertyAnimator viewPropertyAnimator) {
        this.f201188i = qVar;
        this.f201183d = y1Var;
        this.f201184e = i16;
        this.f201185f = view;
        this.f201186g = i17;
        this.f201187h = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i16 = this.f201184e;
        View view = this.f201185f;
        if (i16 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f201186g != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f201187h.setListener(null);
        q qVar = this.f201188i;
        y1 y1Var = this.f201183d;
        qVar.c(y1Var);
        qVar.f201240p.remove(y1Var);
        qVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f201188i.getClass();
    }
}
