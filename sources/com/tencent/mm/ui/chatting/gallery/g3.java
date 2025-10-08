package com.tencent.mm.ui.chatting.gallery;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public final class g3 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ h3 f188944a;

    public g3(h3 h3Var) {
        this.f188944a = h3Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        h3 h3Var = this.f188944a;
        h3Var.j(true);
        dp.b bVar = h3Var.f188979a.f215232q;
        bVar.f215211b.setVisibility(8);
        bVar.f215213d.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
