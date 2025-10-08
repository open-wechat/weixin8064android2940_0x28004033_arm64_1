package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public class g4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180019d;

    public g4(ChatFooter chatFooter) {
        this.f180019d = chatFooter;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f180019d.C3.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
