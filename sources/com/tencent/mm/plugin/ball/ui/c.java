package com.tencent.mm.plugin.ball.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class c extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f87864e;

    public c(d dVar, BallInfo ballInfo) {
        this.f87864e = dVar;
        this.f87863d = ballInfo;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        super.onAnimationEnd(animator);
        this.f87864e.f87866a.f87900b.b0(this.f87863d);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.f87864e.f87866a.f87900b.b0(this.f87863d);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        d dVar = this.f87864e;
        dVar.f87866a.f87901c.l0(false, null);
        dVar.f87866a.l(true);
    }
}
