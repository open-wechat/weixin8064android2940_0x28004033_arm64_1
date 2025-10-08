package com.tencent.mm.plugin.lite.ui;

import android.animation.Animator;
import android.view.ViewPropertyAnimator;

/* loaded from: classes10.dex */
public final class m implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135780d;

    /* renamed from: e */
    public final /* synthetic */ di5.q f135781e;

    /* renamed from: f */
    public final /* synthetic */ a f135782f;

    /* renamed from: g */
    public final /* synthetic */ float f135783g;

    /* renamed from: h */
    public final /* synthetic */ ViewPropertyAnimator f135784h;

    public m(WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView, di5.q qVar, a aVar, float f16, ViewPropertyAnimator viewPropertyAnimator) {
        this.f135780d = wxaHalfScreenLiteAppView;
        this.f135781e = qVar;
        this.f135782f = aVar;
        this.f135783g = f16;
        this.f135784h = viewPropertyAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f135780d.setDoingPropertyAnimation(false);
        StringBuilder sb6 = new StringBuilder("onAnimationEnd the translationX  ");
        float f16 = this.f135783g;
        sb6.append(f16);
        com.tencent.mm.sdk.platformtools.m2.j("ScrollableFrameLayout", sb6.toString(), null);
        a aVar = a.f135726d;
        a aVar2 = this.f135782f;
        if (aVar == aVar2) {
            this.f135784h.alpha(0.0f);
        }
        di5.q qVar = this.f135781e;
        if (qVar != null) {
            qVar.invoke(aVar2, 1, Float.valueOf(f16));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f135780d.setDoingPropertyAnimation(true);
        di5.q qVar = this.f135781e;
        if (qVar != null) {
            qVar.invoke(this.f135782f, 0, Float.valueOf(0.0f));
        }
    }
}
