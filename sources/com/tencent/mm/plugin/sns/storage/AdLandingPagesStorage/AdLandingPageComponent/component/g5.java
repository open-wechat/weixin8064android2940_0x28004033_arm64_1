package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.animation.ObjectAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public abstract class g5 {
    public static final ObjectAnimator a(WeakReference weakReference) {
        SnsMethodCalculate.markStartTimeMs("access$startAnimEnter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayoutKt");
        SnsMethodCalculate.markStartTimeMs("startAnimEnter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayoutKt");
        ObjectAnimator objectAnimator = null;
        try {
            View view = (View) weakReference.get();
            if (view == null) {
                SnsMethodCalculate.markEndTimeMs("startAnimEnter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayoutKt");
            } else {
                view.clearAnimation();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(1000L);
                objectAnimatorOfFloat.start();
                SnsMethodCalculate.markEndTimeMs("startAnimEnter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayoutKt");
                objectAnimator = objectAnimatorOfFloat;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageFloatLinearBtnsLayout", "startAnimEnter error", e16);
            SnsMethodCalculate.markEndTimeMs("startAnimEnter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayoutKt");
        }
        SnsMethodCalculate.markEndTimeMs("access$startAnimEnter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayoutKt");
        return objectAnimator;
    }
}
