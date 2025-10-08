package com.tencent.mm.plugin.profile.ui.tab;

import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;

/* loaded from: classes13.dex */
public final class w3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145468d;

    public w3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145468d = contactWidgetTabBizInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145468d;
        BizProfileDataFetcher bizProfileDataFetcherF = contactWidgetTabBizInfo.f();
        if (bizProfileDataFetcherF != null) {
            String event = contactWidgetTabBizInfo.F;
            kotlin.jvm.internal.o.g(event, "event");
            if (bizProfileDataFetcherF.f145193h) {
                m.f145285b.j(event);
            }
        }
        BizProfileDataFetcher bizProfileDataFetcherF2 = contactWidgetTabBizInfo.f();
        if (bizProfileDataFetcherF2 == null || !bizProfileDataFetcherF2.f145193h) {
            return;
        }
        m.f145285b.h();
    }
}
