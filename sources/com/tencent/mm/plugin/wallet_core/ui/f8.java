package com.tencent.mm.plugin.wallet_core.ui;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public class f8 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ g8 f170242a;

    public f8(g8 g8Var) {
        this.f170242a = g8Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "hy: on flash end", null);
        com.tencent.mm.sdk.platformtools.x3.h(new e8(this));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "hy: on flash start", null);
        com.tencent.mm.sdk.platformtools.x3.h(new d8(this));
    }
}
