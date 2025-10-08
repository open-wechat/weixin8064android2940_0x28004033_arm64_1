package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class w3 extends th5.a implements kotlinx.coroutines.q0 {
    public w3(kotlinx.coroutines.p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRedPacketUrlBtnComp$fetchRedPkgUrl$$inlined$CoroutineExceptionHandler$1");
        pw3.p.c("SnsAd.RedPkgUriBtn", th6);
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRedPacketUrlBtnComp$fetchRedPkgUrl$$inlined$CoroutineExceptionHandler$1");
    }
}
