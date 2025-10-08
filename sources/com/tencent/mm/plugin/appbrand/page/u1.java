package com.tencent.mm.plugin.appbrand.page;

import android.view.animation.Animation;

/* loaded from: classes8.dex */
public final class u1 extends y45.h0 {

    /* renamed from: a */
    public final /* synthetic */ w1 f82028a;

    public u1(w1 w1Var) {
        this.f82028a = w1Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        w1 w1Var = this.f82028a;
        w1Var.setVisibility(8);
        com.tencent.mm.sdk.platformtools.x3.h(new t1(w1Var));
    }
}
