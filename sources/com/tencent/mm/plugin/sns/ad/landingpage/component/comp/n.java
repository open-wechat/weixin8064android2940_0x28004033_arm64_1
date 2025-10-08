package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w f153172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(w wVar) {
        super(0);
        this.f153172d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$params$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$params$2");
        w wVar = this.f153172d;
        String strK0 = wVar.k0();
        SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        Object value = ((oh5.n) wVar.L).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        SnsMethodCalculate.markStartTimeMs("getAdExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        Object value2 = ((oh5.n) wVar.M).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getAdExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        SnsMethodCalculate.markStartTimeMs("getCanvasId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        Object value3 = ((oh5.n) wVar.S).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getCanvasId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        int iH0 = wVar.h0();
        SnsMethodCalculate.markStartTimeMs("getAId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        Object value4 = ((oh5.n) wVar.P).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getAId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        SnsMethodCalculate.markStartTimeMs("getTraceId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        Object value5 = ((oh5.n) wVar.R).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getTraceId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        SnsMethodCalculate.markStartTimeMs("getPId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        Object value6 = ((oh5.n) wVar.Q).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getPId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        mt3.o0 o0Var = new mt3.o0(strK0, (String) value, (String) value2, 1, (String) value3, iH0, (String) value4, (String) value5, (String) value6);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$params$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp$params$2");
        return o0Var;
    }
}
