package com.tencent.mm.plugin.textstatus.ui;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public final class j3 extends kw4.c {

    /* renamed from: f */
    public final di5.l f164076f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(di5.l update) {
        super(0, 1, null);
        kotlin.jvm.internal.o.g(update, "update");
        this.f164076f = update;
        this.f294418b = new kw4.k(0.0f, 0.0f, null, kw4.m.f294428a, 4, null);
    }

    @Override // kw4.g
    public void e(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f164076f.invoke(Float.valueOf(animation.getAnimatedFraction()));
    }
}
