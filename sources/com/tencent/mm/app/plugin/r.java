package com.tencent.mm.app.plugin;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class r implements i40.f0 {
    public r(s sVar) {
    }

    @Override // i40.f0
    public void fail() {
        m2.e("MicroMsg.URISpanHandler", "startLiteApp failed", null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.URISpanHandler", "startLiteApp success", null);
    }
}
