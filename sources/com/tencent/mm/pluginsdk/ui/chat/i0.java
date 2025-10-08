package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public class i0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f180043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f180044e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180045f;

    public i0(ChatFooter chatFooter, float f16, float f17) {
        this.f180045f = chatFooter;
        this.f180043d = f16;
        this.f180044e = f17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ChatFooter chatFooter = this.f180045f;
        chatFooter.f179670b4.setProgress(this.f180043d - fFloatValue);
        chatFooter.f179670b4.setStartAngle(this.f180044e + fFloatValue);
        chatFooter.f179666a4.setProgress(4.0f - fFloatValue);
        chatFooter.f179666a4.setStartAngle((fFloatValue * 2.0f) + 252.0f);
    }
}
