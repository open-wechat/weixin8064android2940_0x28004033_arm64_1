package com.tencent.mm.plugin.ball.service;

import android.animation.Animator;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.ball.view.FloatBallMaskAnimationView;

/* loaded from: classes13.dex */
public class y4 extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f87843d;

    public y4(x4 x4Var, View view) {
        this.f87843d = view;
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        a(animation);
        KeyEvent.Callback callback = this.f87843d;
        if (callback instanceof wt.g0) {
            ((FloatBallMaskAnimationView) ((wt.g0) callback)).a();
        }
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        KeyEvent.Callback callback = this.f87843d;
        if (callback instanceof wt.g0) {
            ((FloatBallMaskAnimationView) ((wt.g0) callback)).a();
        }
    }
}
