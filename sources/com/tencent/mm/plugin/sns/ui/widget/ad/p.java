package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class p implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f161174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f161175e;

    public p(v0 v0Var, int i16) {
        this.f161174d = v0Var;
        this.f161175e = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$7");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        v0 v0Var = this.f161174d;
        TextView textViewL = v0Var.L();
        if (textViewL != null) {
            textViewL.setTranslationY(0.0f);
        }
        float f17 = this.f161175e * fFloatValue;
        TextView textViewL2 = v0Var.L();
        if (textViewL2 != null) {
            textViewL2.setTranslationX(f17);
        }
        TextView textViewL3 = v0Var.L();
        if (textViewL3 != null) {
            textViewL3.setAlpha(1.0f - fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$7");
    }
}
