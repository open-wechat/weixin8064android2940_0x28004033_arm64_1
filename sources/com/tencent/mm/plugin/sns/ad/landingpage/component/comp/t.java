package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w f153219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar) {
        super(0);
        this.f153219d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$weAppPath$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$weAppPath$2");
        js3.c cVarF0 = this.f153219d.f0();
        if (cVarF0 != null) {
            SnsMethodCalculate.markStartTimeMs("getWeAppPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
            SnsMethodCalculate.markEndTimeMs("getWeAppPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
            str = cVarF0.f283936x1;
        } else {
            str = null;
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$weAppPath$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$weAppPath$2");
        return str;
    }
}
