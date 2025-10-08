package com.tencent.mm.ui.chatting;

import android.os.Vibrator;
import android.view.animation.Animation;

/* loaded from: classes10.dex */
public class o2 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2 f189808a;

    public o2(p2 p2Var) {
        this.f189808a = p2Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        ChattingAnimFrame chattingAnimFrame = this.f189808a.f189828d;
        String str = ChattingAnimFrame.W;
        chattingAnimFrame.d();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        p2 p2Var = this.f189808a;
        ((Vibrator) p2Var.f189828d.getContext().getSystemService("vibrator")).vibrate(500L);
        ChattingAnimFrame chattingAnimFrame = p2Var.f189828d;
        x2 x2Var = chattingAnimFrame.V;
        if (x2Var != null) {
            w8 w8Var = (w8) x2Var;
            c9.a(w8Var.f193272c, chattingAnimFrame.S, chattingAnimFrame.R, w8Var.f193270a, w8Var.f193271b);
        }
    }
}
