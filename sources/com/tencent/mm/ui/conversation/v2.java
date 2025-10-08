package com.tencent.mm.ui.conversation;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* loaded from: classes7.dex */
public final class v2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ae1.a f195249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f195250e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f195251f;

    public v2(ae1.a aVar, View view, y2 y2Var) {
        this.f195249d = aVar;
        this.f195250e = view;
        this.f195251f = y2Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue("ratio");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iA = this.f195249d.a(((Float) animatedValue).floatValue());
        this.f195250e.setBackgroundColor(iA);
        ColorDrawable colorDrawable = this.f195251f.f195314c;
        if (colorDrawable != null) {
            colorDrawable.setColor(iA);
        }
    }
}
