package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes2.dex */
public final class f0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f161142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f161143e;

    public f0(int i16, ImageView imageView) {
        this.f161142d = i16;
        this.f161143e = imageView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processThreeImageViews$imageShowAnims$1$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = this.f161142d * (1 - (f16 != null ? f16.floatValue() : 0.0f)) * (-1);
        ImageView imageView = this.f161143e;
        imageView.setTranslationY(fFloatValue);
        imageView.setVisibility(0);
        imageView.setAlpha(1.0f);
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processThreeImageViews$imageShowAnims$1$1");
    }
}
