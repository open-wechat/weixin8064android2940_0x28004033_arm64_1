package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 671;
    public static final String NAME = "jumpDownloaderWidgetForNative";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        String strOptString = jSONObject.optString("appId");
        JsApiJumpDownloaderWidgetForNative$JumpDownloadWidgetRequest jsApiJumpDownloaderWidgetForNative$JumpDownloadWidgetRequest = new JsApiJumpDownloaderWidgetForNative$JumpDownloadWidgetRequest();
        jsApiJumpDownloaderWidgetForNative$JumpDownloadWidgetRequest.f74417d = strOptString;
        r0 r0Var = new r0(this, t8Var, i16);
        Activity activityP0 = t8Var.p0();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(activityP0, AppBrandProcessProxyUI.class, jsApiJumpDownloaderWidgetForNative$JumpDownloadWidgetRequest, r0Var, null);
    }
}
