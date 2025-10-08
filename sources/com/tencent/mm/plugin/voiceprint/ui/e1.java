package com.tencent.mm.plugin.voiceprint.ui;

import android.view.animation.Animation;

/* loaded from: classes13.dex */
public class e1 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f1 f166188a;

    public e1(f1 f1Var) {
        this.f166188a = f1Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        f1 f1Var = this.f166188a;
        if (f1Var != null) {
            f1Var.a();
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        f1 f1Var = this.f166188a;
        if (f1Var != null) {
            f1Var.b();
        }
    }
}
