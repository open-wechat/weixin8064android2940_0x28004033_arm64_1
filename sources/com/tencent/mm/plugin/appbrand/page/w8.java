package com.tencent.mm.plugin.appbrand.page;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.GradientDrawable;

/* loaded from: classes6.dex */
public final class w8 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ GradientDrawable f82097d;

    /* renamed from: e */
    public final /* synthetic */ a9 f82098e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f82099f;

    public w8(GradientDrawable gradientDrawable, a9 a9Var, di5.a aVar) {
        this.f82097d = gradientDrawable;
        this.f82098e = a9Var;
        this.f82099f = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        float fA = r8.a(a9.f81345f);
        float[] fArr = {fA, fA, fA, fA, 0.0f, 0.0f, 0.0f, 0.0f};
        GradientDrawable gradientDrawable = this.f82097d;
        gradientDrawable.setCornerRadii(fArr);
        this.f82098e.f81352e.f302033e.setBackground(gradientDrawable);
        this.f82099f.invoke();
    }
}
