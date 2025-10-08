package com.tencent.mm.plugin.appbrand.ipc;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a0 implements ValueCallback {
    public a0(AppBrandTaskProxyUI appBrandTaskProxyUI) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("MicroMsg.AppBrandTaskProxyUI", "updateRetCallback onReceiveValue ret = %d", (Integer) obj);
    }
}
