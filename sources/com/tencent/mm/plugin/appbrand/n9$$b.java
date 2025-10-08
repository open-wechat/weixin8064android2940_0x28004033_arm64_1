package com.tencent.mm.plugin.appbrand;

import android.webkit.ValueCallback;

/* loaded from: classes.dex */
public final /* synthetic */ class n9$$b implements ValueCallback {
    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWorkerContainer", "onWxConfigReady result=" + ((String) obj), null);
    }
}
