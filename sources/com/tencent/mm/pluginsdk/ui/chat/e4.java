package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public class e4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179989d;

    public e4(ChatFooter chatFooter) {
        this.f179989d = chatFooter;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ChatFooter chatFooter = this.f179989d;
        ((ViewGroup.MarginLayoutParams) chatFooter.C3.getLayoutParams()).width = iIntValue;
        chatFooter.C3.requestLayout();
    }
}
