package com.tencent.mm.plugin.finder.webview;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes7.dex */
public final class c implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ BaseBoxDialogView f128652d;

    /* renamed from: e */
    public final /* synthetic */ boolean f128653e;

    public c(BaseBoxDialogView baseBoxDialogView, boolean z16) {
        this.f128652d = baseBoxDialogView;
        this.f128653e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        boolean z16 = this.f128653e;
        BaseBoxDialogView baseBoxDialogView = this.f128652d;
        baseBoxDialogView.K = z16;
        View view = baseBoxDialogView.f128592m;
        if (view == null) {
            kotlin.jvm.internal.o.o("dialogContainer");
            throw null;
        }
        baseBoxDialogView.f128599s = view.getTranslationY();
        baseBoxDialogView.f128597q = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
