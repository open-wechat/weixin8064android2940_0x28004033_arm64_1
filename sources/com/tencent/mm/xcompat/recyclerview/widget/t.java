package com.tencent.mm.xcompat.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes14.dex */
public class t extends AnimatorListenerAdapter {

    /* renamed from: d */
    public boolean f201254d = false;

    /* renamed from: e */
    public final /* synthetic */ v f201255e;

    public t(v vVar) {
        this.f201255e = vVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f201254d = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f201254d) {
            this.f201254d = false;
            return;
        }
        v vVar = this.f201255e;
        if (((Float) vVar.f201307z.getAnimatedValue()).floatValue() == 0.0f) {
            vVar.A = 0;
            vVar.c(0);
        } else {
            vVar.A = 2;
            vVar.f201300s.invalidate();
        }
    }
}
