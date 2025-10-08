package com.tencent.mm.ui.chatting;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public final class ea extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ia f188503d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(ia iaVar) {
        super(0);
        this.f188503d = iaVar;
    }

    @Override // di5.a
    public Object invoke() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new da(this.f188503d));
        return valueAnimatorOfFloat;
    }
}
