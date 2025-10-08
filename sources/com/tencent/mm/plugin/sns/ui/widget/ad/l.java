package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f161158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f161159e;

    public l(int i16, v0 v0Var) {
        this.f161158d = i16;
        this.f161159e = v0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$3");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = this.f161158d * (1 - (f16 != null ? f16.floatValue() : 0.0f)) * (-1);
        v0 v0Var = this.f161159e;
        ImageView imageViewM = v0Var.M();
        if (imageViewM != null) {
            imageViewM.setTranslationY(fFloatValue);
        }
        ImageView imageViewM2 = v0Var.M();
        if (imageViewM2 != null) {
            imageViewM2.setAlpha(1.0f);
        }
        ImageView imageViewM3 = v0Var.M();
        if (imageViewM3 != null) {
            imageViewM3.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$3");
    }
}
