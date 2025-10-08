package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AdLandingFloatBarCompWrapper$1 f155588d;

    public l(AdLandingFloatBarCompWrapper$1 adLandingFloatBarCompWrapper$1) {
        this.f155588d = adLandingFloatBarCompWrapper$1;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$1$1");
        AdLandingFloatBarCompWrapper$1 adLandingFloatBarCompWrapper$1 = this.f155588d;
        if (!y.L(adLandingFloatBarCompWrapper$1.f155295d)) {
            y yVar = adLandingFloatBarCompWrapper$1.f155295d;
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            yVar.d0();
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            adLandingFloatBarCompWrapper$1.f155295d.Q(true, true);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$1$1");
    }
}
