package com.tencent.mm.plugin.mmsight.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;

/* loaded from: classes3.dex */
public final class j extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnimatorListenerAdapter f140550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f140551e;

    public j(AnimatorListenerAdapter animatorListenerAdapter, ViewPropertyAnimator viewPropertyAnimator) {
        this.f140550d = animatorListenerAdapter;
        this.f140551e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "playReverseAni is record >> ani end", null);
        this.f140550d.onAnimationEnd(animation);
        this.f140551e.setListener(null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "playReverseAni is record >> ani start", null);
        this.f140550d.onAnimationStart(animation);
    }
}
