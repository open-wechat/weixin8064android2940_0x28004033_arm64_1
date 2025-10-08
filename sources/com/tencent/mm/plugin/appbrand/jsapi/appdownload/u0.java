package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes9.dex */
class u0 extends com.tencent.mm.plugin.appbrand.ipc.v {
    private u0() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        String str = appBrandProxyUIProcessTask$ProcessRequest != null ? ((JsApiJumpDownloaderWidgetForNative$JumpDownloadWidgetRequest) appBrandProxyUIProcessTask$ProcessRequest).f74417d : null;
        Intent intent = new Intent();
        intent.putExtra("appId", str);
        intent.putExtra("view_task", true);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).sa(getActivityContext(), intent, new t0(this));
    }
}
