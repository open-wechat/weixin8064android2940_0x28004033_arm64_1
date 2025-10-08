package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public class y3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180336d;

    public y3(ChatFooter chatFooter) {
        this.f180336d = chatFooter;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ChatFooter chatFooter = this.f180336d;
        ViewGroup.LayoutParams layoutParams = chatFooter.f179724n.getLayoutParams();
        layoutParams.width = iIntValue;
        chatFooter.f179724n.setLayoutParams(layoutParams);
        int i16 = chatFooter.f179675c5;
        chatFooter.f179724n.setAlpha((iIntValue - i16) / (chatFooter.f179671b5 - i16));
        chatFooter.z0(Boolean.FALSE);
    }
}
