package com.tencent.mm.plugin.appbrand;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;

/* loaded from: classes8.dex */
public final class ac extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f70571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.h7 f70572e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f70573f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f70574g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ cc f70575h;

    public ac(ObjectAnimator objectAnimator, com.tencent.mm.plugin.appbrand.page.h7 h7Var, int i16, int i17, cc ccVar) {
        this.f70571d = objectAnimator;
        this.f70572e = h7Var;
        this.f70573f = i16;
        this.f70574g = i17;
        this.f70575h = ccVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        ah0.v.T(300L, new zb(this.f70571d, this.f70572e, this.f70573f, this.f70574g, this.f70575h));
    }
}
