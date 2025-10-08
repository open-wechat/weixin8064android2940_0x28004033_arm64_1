package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public int f155370a;

    /* renamed from: b, reason: collision with root package name */
    public long f155371b;

    /* renamed from: c, reason: collision with root package name */
    public long f155372c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f155373d;

    public c(h hVar, b bVar) {
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("endExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$ExposureInfo");
        if (this.f155373d) {
            this.f155373d = false;
            if (this.f155372c > 0) {
                this.f155371b += System.currentTimeMillis() - this.f155372c;
                this.f155372c = 0L;
            }
        }
        SnsMethodCalculate.markEndTimeMs("endExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$ExposureInfo");
    }
}
