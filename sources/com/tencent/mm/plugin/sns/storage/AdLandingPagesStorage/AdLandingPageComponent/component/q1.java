package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q1 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        r1 r1Var;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp$2");
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        synchronized (t1.class) {
            SnsMethodCalculate.markStartTimeMs("unregisterPkgReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
            try {
                r1Var = t1.N;
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdLandingPageAppMarketBtnComp", "unregister broadcast receiver failed", null);
            }
            if (r1Var != null) {
                com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(r1Var);
                t1.N = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageAppMarketBtnComp", "the broadcast receiver unregister", null);
                SnsMethodCalculate.markEndTimeMs("unregisterPkgReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
            } else {
                SnsMethodCalculate.markEndTimeMs("unregisterPkgReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp$2");
    }
}
