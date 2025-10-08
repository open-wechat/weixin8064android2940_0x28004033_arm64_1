package com.tencent.mm.plugin.sns.ui;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class ne implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f160025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsBaseGalleryUI f160026e;

    public ne(SnsBaseGalleryUI snsBaseGalleryUI, int i16) {
        this.f160026e = snsBaseGalleryUI;
        this.f160025d = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$8");
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        SnsBaseGalleryUI snsBaseGalleryUI = this.f160026e;
        if (fFloatValue <= 0.1f) {
            SnsBaseGalleryUI.M6(snsBaseGalleryUI).setAlpha(10.0f * fFloatValue);
        } else if (fFloatValue >= 0.9f) {
            SnsBaseGalleryUI.M6(snsBaseGalleryUI).setAlpha((1.0f - fFloatValue) * 10.0f);
        }
        SnsBaseGalleryUI.M6(snsBaseGalleryUI).setTranslationY(fFloatValue * (this.f160025d - SnsBaseGalleryUI.M6(snsBaseGalleryUI).getHeight()));
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$8");
    }
}
