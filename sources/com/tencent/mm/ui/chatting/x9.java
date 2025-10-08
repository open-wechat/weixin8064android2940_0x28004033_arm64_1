package com.tencent.mm.ui.chatting;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public final class x9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ia f193298d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9(ia iaVar) {
        super(0);
        this.f193298d = iaVar;
    }

    @Override // di5.a
    public Object invoke() {
        float[] fArr = new float[2];
        ia iaVar = this.f193298d;
        fArr[0] = iaVar.f189628t != null ? r2.intValue() : iaVar.f189617f;
        fArr[1] = 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new w9(iaVar));
        return valueAnimatorOfFloat;
    }
}
