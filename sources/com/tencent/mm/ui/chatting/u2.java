package com.tencent.mm.ui.chatting;

import android.view.animation.Animation;
import com.tencent.mm.plugin.gif.MMAnimateView;

/* loaded from: classes10.dex */
public class u2 extends q2 {

    /* renamed from: a */
    public final /* synthetic */ w2 f190222a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(w2 w2Var, ChattingAnimFrame chattingAnimFrame) {
        super(w2Var.f193263g);
        this.f190222a = w2Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        w2 w2Var = this.f190222a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "onAnimationEnd: %s", w2Var.f193262f);
        MMAnimateView mMAnimateView = w2Var.f193262f;
        if (mMAnimateView != null) {
            mMAnimateView.post(new v2(w2Var));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingAnimFrame", "mTargetView is NULL.", null);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        w2 w2Var = this.f190222a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "onAnimationStart: %s", w2Var.f193262f);
        MMAnimateView mMAnimateView = w2Var.f193262f;
        if (mMAnimateView != null) {
            mMAnimateView.postDelayed(new t2(this), w2Var.f193261e);
        }
    }
}
