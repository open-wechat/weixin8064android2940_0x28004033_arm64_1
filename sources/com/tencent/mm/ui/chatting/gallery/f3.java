package com.tencent.mm.ui.chatting.gallery;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public final class f3 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ h3 f188903a;

    public f3(h3 h3Var) {
        this.f188903a = h3Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        h3 h3Var = this.f188903a;
        h3Var.j(true);
        dp.a aVar = h3Var.f188979a.f215231p;
        aVar.f215209h.setVisibility(8);
        aVar.f215205d.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
