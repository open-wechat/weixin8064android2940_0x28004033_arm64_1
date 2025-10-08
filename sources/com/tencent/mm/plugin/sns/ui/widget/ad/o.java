package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f161171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f161172e;

    public o(v0 v0Var, int i16) {
        this.f161171d = v0Var;
        this.f161172e = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$6");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        v0 v0Var = this.f161171d;
        ImageView imageViewM = v0Var.M();
        if (imageViewM != null) {
            imageViewM.setTranslationY(0.0f);
        }
        float f17 = this.f161172e * fFloatValue;
        ImageView imageViewM2 = v0Var.M();
        if (imageViewM2 != null) {
            imageViewM2.setTranslationX(f17);
        }
        ImageView imageViewM3 = v0Var.M();
        if (imageViewM3 != null) {
            imageViewM3.setAlpha(1.0f - fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$6");
    }
}
