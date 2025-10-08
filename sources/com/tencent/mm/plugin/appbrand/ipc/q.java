package com.tencent.mm.plugin.appbrand.ipc;

import android.content.Intent;

/* loaded from: classes13.dex */
public class q implements ue.k {

    /* renamed from: a */
    public final /* synthetic */ AppBrandProxyTransparentUIProcessTask f74019a;

    public q(AppBrandProxyTransparentUIProcessTask appBrandProxyTransparentUIProcessTask) {
        this.f74019a = appBrandProxyTransparentUIProcessTask;
    }

    @Override // ue.k
    public void onResult(int i16, Intent intent) {
        AppBrandProxyTransparentUIProcessTask appBrandProxyTransparentUIProcessTask = this.f74019a;
        appBrandProxyTransparentUIProcessTask.f73952e.mmOnActivityResult(appBrandProxyTransparentUIProcessTask.hashCode() & 65535, i16, intent);
    }
}
