package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class zb extends f {
    public static final int CTRL_INDEX = 444;
    public static final String NAME = "resumeDownloadTask";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        new JsApiResumeDownloadTask$ResumeDownloadTask(this, (com.tencent.mm.plugin.appbrand.t8) lVar, i16, jSONObject).d();
    }
}
