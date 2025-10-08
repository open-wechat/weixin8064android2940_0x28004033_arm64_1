package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ nx3.u f155605d;

    /* renamed from: e */
    public final /* synthetic */ Button f155606e;

    public m(y yVar, nx3.u uVar, Button button) {
        this.f155605d = uVar;
        this.f155606e = button;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$10");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f155605d.Z)) {
            Integer num = (Integer) valueAnimator.getAnimatedValue();
            Drawable drawable = this.f155606e.getCompoundDrawables()[0];
            if (drawable != null) {
                drawable.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_ATOP);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$10");
    }
}
