package com.tencent.mm.ui.tipsbar;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatTipsBarGroup f196726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f196727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f196728f;

    public j(ChatTipsBarGroup chatTipsBarGroup, int i16, int i17) {
        this.f196726d = chatTipsBarGroup;
        this.f196727e = i16;
        this.f196728f = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        ChatTipsBarGroup chatTipsBarGroup = this.f196726d;
        chatTipsBarGroup.f196696m.setOutlineProvider(new i(this.f196727e, this.f196728f, animatedFraction));
        chatTipsBarGroup.f196696m.invalidate();
    }
}
