package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public class m3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180102d;

    public m3(ChatFooter chatFooter) {
        this.f180102d = chatFooter;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ChatFooter chatFooter = this.f180102d;
        ((ViewGroup.MarginLayoutParams) chatFooter.C3.getLayoutParams()).height = iIntValue;
        chatFooter.C3.requestLayout();
    }
}
