package com.tencent.mm.ui.chatting.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public final class w extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f190400d;

    public w(h0 h0Var) {
        this.f190400d = h0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ViewGroup viewGroup = this.f190400d.f190353g;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }
}
