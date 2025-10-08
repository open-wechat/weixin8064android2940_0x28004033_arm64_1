package com.tencent.mm.ui.widget.dialog;

import android.view.animation.Animation;

/* loaded from: classes7.dex */
public class k implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ r f198499a;

    public k(r rVar) {
        this.f198499a = rVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        r rVar = this.f198499a;
        rVar.f198585f.C.setVisibility(0);
        rVar.f198585f.p(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        g0 g0Var = this.f198499a.f198585f;
        g0.b(g0Var, g0Var.I);
    }
}
