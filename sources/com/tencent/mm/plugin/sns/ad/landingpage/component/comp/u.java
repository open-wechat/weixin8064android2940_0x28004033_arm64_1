package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f153225d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar) {
        super(0);
        this.f153225d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        Integer numValueOf;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$weAppType$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$weAppType$2");
        js3.c cVarF0 = this.f153225d.f0();
        if (cVarF0 != null) {
            SnsMethodCalculate.markStartTimeMs("getWeAppType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
            SnsMethodCalculate.markEndTimeMs("getWeAppType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
            numValueOf = Integer.valueOf(cVarF0.f283937y1);
        } else {
            numValueOf = null;
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$weAppType$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$weAppType$2");
        return numValueOf;
    }
}
