package com.tencent.mm.ui.conversation;

import android.view.animation.Animation;

/* loaded from: classes9.dex */
public class a0 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseConversationUI f194506a;

    public a0(BaseConversationUI baseConversationUI) {
        this.f194506a = baseConversationUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) throws SecurityException, IllegalArgumentException {
        rg0.j1.e().o();
        com.tencent.mm.sdk.platformtools.x3.m(0);
        this.f194506a.L6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseConversationUI", "klem pop out onAnimationEnd", null);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) throws SecurityException, IllegalArgumentException {
        rg0.j1.e().p();
        com.tencent.mm.sdk.platformtools.x3.m(-8);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseConversationUI", "klem pop out onAnimationStart", null);
        this.f194506a.K6(true, 0);
    }
}
