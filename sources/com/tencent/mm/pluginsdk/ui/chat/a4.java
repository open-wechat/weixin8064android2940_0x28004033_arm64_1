package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.Animator;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public class a4 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179864d;

    public a4(ChatFooter chatFooter) {
        this.f179864d = chatFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        ChatFooter chatFooter = this.f179864d;
        chatFooter.f179724n.setVisibility(0);
        chatFooter.f179777w.setVisibility(8);
        chatFooter.Q0(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ChatFooter chatFooter = this.f179864d;
        ViewGroup.LayoutParams layoutParams = chatFooter.f179724n.getLayoutParams();
        layoutParams.width = -2;
        chatFooter.f179724n.setLayoutParams(layoutParams);
        chatFooter.f179777w.setVisibility(8);
        chatFooter.Q0(false);
        boolean z16 = chatFooter.K2;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "animShowSendBtn onAnimationEnd!! cansend change:%s", Boolean.valueOf(z16));
            chatFooter.f179777w.setVisibility(0);
            chatFooter.Q0(true);
            chatFooter.r();
        }
        chatFooter.f179719m.h();
        chatFooter.post(new z3(this));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        ChatFooter chatFooter = this.f179864d;
        chatFooter.f179724n.setVisibility(0);
        chatFooter.f179719m.getSizeAnimController().a(false);
    }
}
