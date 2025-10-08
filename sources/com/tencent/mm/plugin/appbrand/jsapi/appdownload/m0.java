package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 442;
    public static final String NAME = "installDownloadTask";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        new JsApiInstallDownloadTask$InstallDownloadTask(this, lVar, i16, jSONObject).d();
    }
}
