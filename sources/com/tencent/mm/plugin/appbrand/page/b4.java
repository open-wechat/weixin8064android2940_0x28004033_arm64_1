package com.tencent.mm.plugin.appbrand.page;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes8.dex */
public class b4 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd f81382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f81383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f81384f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g3 f81385g;

    public b4(g3 g3Var, qd qdVar, u2 u2Var, u2 u2Var2) {
        this.f81385g = g3Var;
        this.f81382d = qdVar;
        this.f81383e = u2Var;
        this.f81384f = u2Var2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        this.f81385g.l(this.f81382d, this.f81383e, this.f81384f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.f81385g.m(this.f81382d, this.f81383e, this.f81384f);
    }
}
