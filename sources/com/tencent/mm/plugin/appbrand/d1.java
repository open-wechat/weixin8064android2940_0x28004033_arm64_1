package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.autogen.events.XWebViewInitCompleteEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public final class d1 extends com.tencent.mm.sdk.event.n {
    public d1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        XWebViewInitCompleteEvent event = (XWebViewInitCompleteEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!WebView.K0()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.r4.H("MicroMsg.AppBrandPersistentRuntimeConfig").putBoolean("KEY_XWEB_INSTALLED", com.tencent.xweb.z2.k(2003));
        return false;
    }
}
