package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class p extends v0 {
    public p(r rVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        m2.j("MicroMsg.JsApiNFCStartHCE", "AppBrandLifeCycle onDestroy", null);
        synchronized (d.class) {
            d.f77529b = true;
        }
    }
}
