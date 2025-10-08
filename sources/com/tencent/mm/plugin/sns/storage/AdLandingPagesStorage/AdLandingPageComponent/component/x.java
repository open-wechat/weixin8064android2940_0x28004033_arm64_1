package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ nx3.u f156062d;

    /* renamed from: e */
    public final /* synthetic */ Button f156063e;

    /* renamed from: f */
    public final /* synthetic */ y f156064f;

    public x(y yVar, nx3.u uVar, Button button) {
        this.f156064f = yVar;
        this.f156062d = uVar;
        this.f156063e = button;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Drawable drawable;
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$9");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156062d.Z) && (drawable = this.f156063e.getCompoundDrawables()[0]) != null) {
            drawable.setColorFilter(is4.a.d(this.f156064f.f155306d, R.color.aaw), PorterDuff.Mode.SRC_ATOP);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$9");
    }
}
