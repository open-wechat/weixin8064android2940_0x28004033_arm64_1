package t90;

import com.tencent.mm.autogen.events.AdLandingPagesDownloadEventEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.AdLandingPagesDownloadEventListener");
        AdLandingPagesDownloadEventEvent adLandingPagesDownloadEventEvent = (AdLandingPagesDownloadEventEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.AdLandingPagesDownloadEventListener");
        if (rg0.j1.a()) {
            String str = adLandingPagesDownloadEventEvent.f51314g.f212974a;
            if (!x8.K0(str)) {
                SnsMethodCalculate.markStartTimeMs("preDownloadAdLandingPagesForMsg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
                if (x8.K0(str)) {
                    SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPagesForMsg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
                } else {
                    ((rd5.t0) rd5.t0.f344539d).g(new mx3.c1(str));
                    SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPagesForMsg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.AdLandingPagesDownloadEventListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdLandingPagesDownloadEventListener", "AdLandingPagesDownloadEventEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.AdLandingPagesDownloadEventListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.AdLandingPagesDownloadEventListener");
        return false;
    }
}
