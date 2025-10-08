package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public class n3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180117d;

    public n3(ChatFooter chatFooter) {
        this.f180117d = chatFooter;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ChatFooter chatFooter = this.f180117d;
        chatFooter.C3.getLayoutParams().height = iIntValue;
        chatFooter.C3.requestLayout();
    }
}
