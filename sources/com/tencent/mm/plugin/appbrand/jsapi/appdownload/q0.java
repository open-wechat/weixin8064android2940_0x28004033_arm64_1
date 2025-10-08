package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 658;
    public static final String NAME = "installDownloadTaskForNative";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        new JsApiInstallDownloadTaskForNative$InstallDownloadTask(this, lVar, i16, jSONObject).d();
    }
}
