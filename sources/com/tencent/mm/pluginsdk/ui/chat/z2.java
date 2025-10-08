package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import com.tencent.mm.ui.lk;

/* loaded from: classes7.dex */
public class z2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180355d;

    public z2(ChatFooter chatFooter) {
        this.f180355d = chatFooter;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ChatFooter chatFooter = this.f180355d;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) chatFooter.f179699h4.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) chatFooter.f179704i4.getLayoutParams();
        if (chatFooter.f179795y4 == valueAnimator) {
            layoutParams.width = lk.a(chatFooter.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
            layoutParams2.width = lk.a(chatFooter.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
        } else if (chatFooter.f179800z4 == valueAnimator) {
            layoutParams.height = lk.a(chatFooter.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
            layoutParams2.height = lk.a(chatFooter.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
        } else if (chatFooter.A4 == valueAnimator) {
            layoutParams.topMargin = lk.a(chatFooter.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
            layoutParams2.topMargin = lk.a(chatFooter.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
        } else if (chatFooter.B4 == valueAnimator) {
            layoutParams.rightMargin = lk.a(chatFooter.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
            layoutParams2.rightMargin = lk.a(chatFooter.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
        } else if (chatFooter.C4 == valueAnimator) {
            layoutParams.bottomMargin = lk.a(chatFooter.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
            layoutParams2.bottomMargin = lk.a(chatFooter.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
        chatFooter.f179699h4.setLayoutParams(layoutParams);
        chatFooter.f179704i4.setLayoutParams(layoutParams2);
    }
}
