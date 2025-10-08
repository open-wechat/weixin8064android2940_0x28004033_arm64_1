package com.tencent.mm.plugin.ball.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.sdk.platformtools.x3;
import ki1.n2;

/* loaded from: classes3.dex */
public class d0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zh1.x f87867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n2 f87868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fi1.b f87869f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wh1.w f87870g;

    public d0(zh1.x xVar, n2 n2Var, fi1.b bVar, wh1.w wVar) {
        this.f87867d = xVar;
        this.f87868e = n2Var;
        this.f87869f = bVar;
        this.f87870g = wVar;
    }

    public final void a() {
        zh1.x xVar = this.f87867d;
        xVar.d0(false);
        xVar.S(1.0f);
        x3.h(new b0(this));
        this.f87869f.onAnimationEnd();
        x3.i(new c0(this), 300L);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        a();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        a();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationCancel(animator);
        zh1.x xVar = this.f87867d;
        xVar.d0(true);
        xVar.q(true);
        xVar.S(0.0f);
    }
}
