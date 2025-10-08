package com.tencent.mm.ui.tipsbar;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatTipsBarGroup f196719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f196720e;

    public g(ChatTipsBarGroup chatTipsBarGroup, int i16) {
        this.f196719d = chatTipsBarGroup;
        this.f196720e = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        ChatTipsBarGroup chatTipsBarGroup = this.f196719d;
        chatTipsBarGroup.f196691e.setOutlineProvider(new f(this.f196720e, animatedFraction));
        chatTipsBarGroup.f196691e.invalidate();
    }
}
