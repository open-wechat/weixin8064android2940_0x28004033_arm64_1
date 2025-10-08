package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f161151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f161152e;

    public j(int i16, v0 v0Var) {
        this.f161151d = i16;
        this.f161152e = v0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = this.f161151d * (f16 != null ? f16.floatValue() : 0.0f);
        v0 v0Var = this.f161152e;
        TextView textViewC = v0Var.C();
        if (textViewC != null) {
            textViewC.setAlpha(1.0f);
        }
        TextView textViewC2 = v0Var.C();
        if (textViewC2 != null) {
            textViewC2.setTranslationY(fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$1");
    }
}
