package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f161154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f161155e;

    public k(int i16, v0 v0Var) {
        this.f161154d = i16;
        this.f161155e = v0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$2");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = this.f161154d * (f16 != null ? f16.floatValue() : 0.0f);
        v0 v0Var = this.f161155e;
        TextView textViewB = v0Var.B();
        if (textViewB != null) {
            textViewB.setAlpha(1.0f);
        }
        TextView textViewB2 = v0Var.B();
        if (textViewB2 != null) {
            textViewB2.setTranslationY(fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$2");
    }
}
