package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ View f155622d;

    /* renamed from: e */
    public final /* synthetic */ nx3.u f155623e;

    /* renamed from: f */
    public final /* synthetic */ Button f155624f;

    /* renamed from: g */
    public final /* synthetic */ y f155625g;

    public n(y yVar, View view, nx3.u uVar, Button button) {
        this.f155625g = yVar;
        this.f155622d = view;
        this.f155623e = uVar;
        this.f155624f = button;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        nx3.u uVar = this.f155623e;
        View view = this.f155622d;
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$11");
        try {
            Integer num = (Integer) valueAnimator.getAnimatedValue();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = num.intValue();
            view.setLayoutParams(layoutParams);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(uVar.Z)) {
                nr3.d4.a(this.f155625g.f155306d, this.f155624f, num.intValue(), uVar);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$11");
    }
}
