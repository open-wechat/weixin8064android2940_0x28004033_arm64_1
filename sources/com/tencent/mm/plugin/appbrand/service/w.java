package com.tencent.mm.plugin.appbrand.service;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class w implements ValueCallback {
    public w(j jVar) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "hy: eval WAService.js result %s", (String) obj);
    }
}
