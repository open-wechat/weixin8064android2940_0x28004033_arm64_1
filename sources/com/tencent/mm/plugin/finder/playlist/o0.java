package com.tencent.mm.plugin.finder.playlist;

import android.view.animation.Animation;

/* loaded from: classes2.dex */
public final class o0 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ p0 f115477a;

    public o0(p0 p0Var) {
        this.f115477a = p0Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f115477a.f115490n = false;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.f115477a.f115490n = true;
    }
}
