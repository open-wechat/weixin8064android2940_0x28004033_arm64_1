package com.tencent.mm.plugin.scanner;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes3.dex */
public final class j0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiCodeMaskView f149412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f149413e;

    public j0(MultiCodeMaskView multiCodeMaskView, m0 m0Var) {
        this.f149412d = multiCodeMaskView;
        this.f149413e = m0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        x3.i(new i0(this.f149412d, this.f149413e), 50L);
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
