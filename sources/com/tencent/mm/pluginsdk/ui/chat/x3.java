package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.Animator;

/* loaded from: classes7.dex */
public class x3 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180323d;

    public x3(ChatFooter chatFooter) {
        this.f180323d = chatFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f180323d.f179724n.setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ChatFooter chatFooter = this.f180323d;
        boolean z16 = chatFooter.K2;
        if (!z16) {
            chatFooter.f179724n.setVisibility(8);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "animHideSendBtn onAnimationEnd!! cansend change:%s", Boolean.valueOf(z16));
            chatFooter.s();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f180323d.f179724n.setVisibility(0);
    }
}
