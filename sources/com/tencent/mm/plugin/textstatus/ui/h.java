package com.tencent.mm.plugin.textstatus.ui;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes7.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f164011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f164012e;

    public h(b bVar, View view) {
        this.f164011d = bVar;
        this.f164012e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue() / this.f164011d.f163791a;
        View view = this.f164012e;
        view.setScaleX(fFloatValue);
        view.setScaleY(fFloatValue);
    }
}
