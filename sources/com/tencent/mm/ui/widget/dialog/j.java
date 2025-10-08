package com.tencent.mm.ui.widget.dialog;

import android.view.animation.Animation;

/* loaded from: classes7.dex */
public class j implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ r f198494a;

    public j(r rVar) {
        this.f198494a = rVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        r rVar = this.f198494a;
        rVar.f198585f.C.setVisibility(8);
        rVar.f198585f.p(0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        g0 g0Var = this.f198494a.f198585f;
        g0.b(g0Var, g0Var.G);
    }
}
