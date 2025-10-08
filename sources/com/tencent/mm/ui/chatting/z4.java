package com.tencent.mm.ui.chatting;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes6.dex */
public class z4 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingFooterMoreBtnBar f193342d;

    public z4(ChattingFooterMoreBtnBar chattingFooterMoreBtnBar) {
        this.f193342d = chattingFooterMoreBtnBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f193342d.f186587h.setVisibility(8);
    }
}
