package com.tencent.mm.plugin.scanner;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes3.dex */
public final class k0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiCodeMaskView f149418d;

    public k0(MultiCodeMaskView multiCodeMaskView) {
        this.f149418d = multiCodeMaskView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i16 = 0;
        for (Object obj : this.f149418d.getMGreenPointViewList()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            View view = (View) obj;
            view.setScaleX(fFloatValue);
            view.setScaleY(fFloatValue);
            i16 = i17;
        }
    }
}
