package com.tencent.mm.plugin.finder.webview;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes7.dex */
public final class e implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ BaseBoxDialogView f128662d;

    /* renamed from: e */
    public final /* synthetic */ int f128663e;

    public e(BaseBoxDialogView baseBoxDialogView, int i16) {
        this.f128662d = baseBoxDialogView;
        this.f128663e = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f128662d.L = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BaseBoxDialogView baseBoxDialogView = this.f128662d;
        baseBoxDialogView.L = false;
        x3.h(new d(baseBoxDialogView, this.f128663e));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = BaseBoxDialogView.f128584x0;
        this.f128662d.getClass();
    }
}
