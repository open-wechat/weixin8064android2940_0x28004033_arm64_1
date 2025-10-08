package com.tencent.mm.plugin.wallet_core.ui;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public class p7 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ q7 f170540a;

    public p7(q7 q7Var) {
        this.f170540a = q7Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdCustomDialog", "hy: on flash end", null);
        com.tencent.mm.sdk.platformtools.x3.h(new o7(this));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdCustomDialog", "hy: on flash start", null);
        com.tencent.mm.sdk.platformtools.x3.h(new n7(this));
    }
}
