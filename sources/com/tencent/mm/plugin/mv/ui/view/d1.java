package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class d1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f142999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f143000e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f143001f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f143002g;

    public d1(View view, di5.l lVar, int i16, int i17) {
        this.f142999d = view;
        this.f143000e = lVar;
        this.f143001f = i16;
        this.f143002g = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kotlin.jvm.internal.o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = this.f142999d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iIntValue;
        view.setLayoutParams(layoutParams);
        di5.l lVar = this.f143000e;
        if (lVar != null) {
            int i16 = this.f143001f;
            lVar.invoke(Float.valueOf((iIntValue - i16) / (this.f143002g - i16)));
        }
    }
}
