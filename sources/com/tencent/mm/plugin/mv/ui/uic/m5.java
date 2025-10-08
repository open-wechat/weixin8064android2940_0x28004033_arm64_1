package com.tencent.mm.plugin.mv.ui.uic;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes10.dex */
public final class m5 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ z5 f142477d;

    public m5(z5 z5Var) {
        this.f142477d = z5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ((RoundedCornerFrameLayout) ((oh5.n) this.f142477d.f142755f).getValue()).setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ((RoundedCornerFrameLayout) ((oh5.n) this.f142477d.f142755f).getValue()).setAlpha(0.0f);
    }
}
