package com.tencent.mm.plugin.lite.ui;

import android.animation.Animator;

/* loaded from: classes10.dex */
public final class g implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ ScrollableFrameLayout f135749d;

    /* renamed from: e */
    public final /* synthetic */ di5.q f135750e;

    /* renamed from: f */
    public final /* synthetic */ a f135751f;

    /* renamed from: g */
    public final /* synthetic */ float f135752g;

    public g(ScrollableFrameLayout scrollableFrameLayout, di5.q qVar, a aVar, float f16) {
        this.f135749d = scrollableFrameLayout;
        this.f135750e = qVar;
        this.f135751f = aVar;
        this.f135752g = f16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f135749d.f135652w = false;
        StringBuilder sb6 = new StringBuilder("onAnimationEnd the translationY  ");
        float f16 = this.f135752g;
        sb6.append(f16);
        com.tencent.mm.sdk.platformtools.m2.j("ScrollableFrameLayout", sb6.toString(), null);
        di5.q qVar = this.f135750e;
        if (qVar != null) {
            qVar.invoke(this.f135751f, 1, Float.valueOf(f16));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f135749d.f135652w = true;
        di5.q qVar = this.f135750e;
        if (qVar != null) {
            qVar.invoke(this.f135751f, 0, Float.valueOf(0.0f));
        }
    }
}
