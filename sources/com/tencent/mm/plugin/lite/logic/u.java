package com.tencent.mm.plugin.lite.logic;

/* loaded from: classes8.dex */
public class u implements i40.f0 {
    public u(v vVar) {
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", "jsApiOpenLiteApp fail", null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", "jsApiOpenLiteApp success.", null);
    }
}
