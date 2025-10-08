package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.animation.Animation;

/* loaded from: classes2.dex */
public final class lt implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bu f127049a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bd0.r1 f127050b;

    public lt(bu buVar, bd0.r1 r1Var) {
        this.f127049a = buVar;
        this.f127050b = r1Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f127049a.f125893g = this.f127050b;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
