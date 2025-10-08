package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class h1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 443;
    public static final String NAME = "pauseDownloadTask";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        new JsApiPauseDownloadTask$PauseDownloadTask(this, (com.tencent.mm.plugin.appbrand.service.c0) lVar, i16, jSONObject).d();
    }
}
