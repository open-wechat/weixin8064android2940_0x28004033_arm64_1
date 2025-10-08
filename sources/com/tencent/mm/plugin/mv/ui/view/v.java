package com.tencent.mm.plugin.mv.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public final class v extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ a0 f143144d;

    public v(a0 a0Var) {
        this.f143144d = a0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        a0 a0Var = this.f143144d;
        a0Var.f142957q = false;
        a0Var.f142948e.invalidate();
    }
}
