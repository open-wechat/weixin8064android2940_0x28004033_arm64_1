package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes2.dex */
public final class s0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f161191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f161192e;

    public s0(int i16, ImageView imageView) {
        this.f161191d = i16;
        this.f161192e = imageView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$imageShowAnims$1$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = this.f161191d * (1 - (f16 != null ? f16.floatValue() : 0.0f)) * (-1);
        ImageView imageView = this.f161192e;
        imageView.setTranslationY(fFloatValue);
        imageView.setVisibility(0);
        imageView.setAlpha(1.0f);
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$imageShowAnims$1$1");
    }
}
