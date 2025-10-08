package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class n implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f161169d;

    public n(v0 v0Var) {
        this.f161169d = v0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$5");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        v0 v0Var = this.f161169d;
        TextView textViewC = v0Var.C();
        if (textViewC != null) {
            textViewC.setTranslationY(0.0f);
        }
        TextView textViewB = v0Var.B();
        if (textViewB != null) {
            textViewB.setTranslationY(0.0f);
        }
        TextView textViewC2 = v0Var.C();
        if (textViewC2 != null) {
            textViewC2.setAlpha(fFloatValue);
        }
        TextView textViewB2 = v0Var.B();
        if (textViewB2 != null) {
            textViewB2.setAlpha(fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$5");
    }
}
