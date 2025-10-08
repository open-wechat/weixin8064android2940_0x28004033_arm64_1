package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.autogen.events.WxaPkgPreConnectCDNEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes6.dex */
public final class j6 extends com.tencent.mm.sdk.event.n {
    public j6() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WxaPkgPreConnectCDNEvent event = (WxaPkgPreConnectCDNEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        Integer num = event.f52348g != null ? 0 : null;
        if (num != null && num.intValue() == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(368, 71);
        } else if (num != null && num.intValue() == 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(368, 73);
        }
        return false;
    }
}
