package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class j1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 659;
    public static final String NAME = "pauseDownloadTaskForNative";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void A(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) {
        new JsApiPauseDownloadTaskForNative$PauseDownloadTask(this, c0Var, i16, jSONObject).d();
    }
}
