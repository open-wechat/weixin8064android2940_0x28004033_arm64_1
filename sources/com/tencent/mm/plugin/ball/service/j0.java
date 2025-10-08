package com.tencent.mm.plugin.ball.service;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class j0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f87750e;

    public j0(s sVar, BallInfo ballInfo) {
        this.f87750e = sVar;
        this.f87749d = ballInfo;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        if (this.f87750e.f87812k) {
            return;
        }
        this.f87750e.l(this.f87749d, 1.0f);
    }
}
