package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.autogen.events.GetHbCoverStateEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.zf;

/* loaded from: classes4.dex */
class AdLandingPageGetHBCoverBtnComp$2 extends IListener<GetHbCoverStateEvent> {

    /* renamed from: d */
    public final /* synthetic */ j5 f155302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLandingPageGetHBCoverBtnComp$2(j5 j5Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f155302d = j5Var;
        this.__eventId = -1796244288;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp$2");
        GetHbCoverStateEvent getHbCoverStateEvent = (GetHbCoverStateEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp$2");
        try {
            StringBuilder sb6 = new StringBuilder("GetHbCoverStateEvent callback, hbCoverId=");
            zf zfVar = getHbCoverStateEvent.f51744g;
            sb6.append(zfVar.f214737a);
            sb6.append(", state=");
            sb6.append(zfVar.f214738b);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageGetHBCoverBtnComp", sb6.toString(), null);
            if (this.f155302d.B.f315154t1.equals(zfVar.f214737a) && zfVar.f214738b == 0) {
                com.tencent.mm.sdk.platformtools.x3.h(new i5(this));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageGetHBCoverBtnComp", "GetHbCoverStateEvent exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp$2");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp$2");
        return false;
    }
}
