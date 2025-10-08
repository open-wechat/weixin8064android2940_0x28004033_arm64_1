package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Bundle;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.events.WxaPkgCDNDownloaderEventEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.f30;

/* loaded from: classes8.dex */
public final class g6 extends com.tencent.mm.sdk.event.n {
    public g6() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Bundle bundle;
        Bundle bundle2;
        WxaPkgCDNDownloaderEventEvent event = (WxaPkgCDNDownloaderEventEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (rg0.j1.a()) {
            CdnLogic.WebPageProfile webPageProfile = null;
            f30 f30Var = event.f52346g;
            if (y4.b(f30Var != null ? f30Var.f212784b : null)) {
                int i16 = f30Var.f212783a;
                if (i16 == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(368, 74);
                } else if (i16 == 2) {
                    com.tencent.mm.pluginsdk.res.downloader.model.v vVar = f30Var.f212785c;
                    if (vVar == null || vVar.f179430g != 2) {
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var.y(368, 77);
                        com.tencent.mm.pluginsdk.res.downloader.model.v vVar2 = f30Var.f212785c;
                        if (vVar2 != null && (bundle = vVar2.f179433j) != null) {
                            webPageProfile = (CdnLogic.WebPageProfile) bundle.getParcelable("RESPONSE_KEY_CRONET_PERFORMANCE");
                        }
                        if (webPageProfile != null && webPageProfile.socketReused) {
                            g0Var.y(368, 78);
                        }
                    } else {
                        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var2.y(368, 75);
                        com.tencent.mm.pluginsdk.res.downloader.model.v vVar3 = f30Var.f212785c;
                        if (vVar3 != null && (bundle2 = vVar3.f179433j) != null) {
                            webPageProfile = (CdnLogic.WebPageProfile) bundle2.getParcelable("RESPONSE_KEY_CRONET_PERFORMANCE");
                        }
                        if (webPageProfile != null && webPageProfile.socketReused) {
                            g0Var2.y(368, 76);
                        }
                    }
                }
            }
        }
        return false;
    }
}
