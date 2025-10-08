package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.autogen.events.SnsAdEggCardEncoreEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x implements wv3.x {
    public x(b0 b0Var) {
    }

    @Override // wv3.x
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent$1");
        SnsAdEggCardEncoreEvent snsAdEggCardEncoreEvent = new SnsAdEggCardEncoreEvent();
        snsAdEggCardEncoreEvent.f52131g.getClass();
        snsAdEggCardEncoreEvent.e();
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent$1");
    }
}
