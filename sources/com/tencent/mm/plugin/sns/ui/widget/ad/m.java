package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f161165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f161166e;

    public m(int i16, v0 v0Var) {
        this.f161165d = i16;
        this.f161166e = v0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$4");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = this.f161165d * (1 - (f16 != null ? f16.floatValue() : 0.0f)) * (-1);
        v0 v0Var = this.f161166e;
        TextView textViewL = v0Var.L();
        if (textViewL != null) {
            textViewL.setTranslationY(fFloatValue);
        }
        TextView textViewL2 = v0Var.L();
        if (textViewL2 != null) {
            textViewL2.setAlpha(1.0f);
        }
        TextView textViewL3 = v0Var.L();
        if (textViewL3 != null) {
            textViewL3.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$4");
    }
}
