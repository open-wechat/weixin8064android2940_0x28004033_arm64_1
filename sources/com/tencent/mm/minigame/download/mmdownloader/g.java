package com.tencent.mm.minigame.download.mmdownloader;

import com.tencent.mm.plugin.appbrand.jsapi.appdownload.JsApiResumeDownloadTaskForNative$ResumeDownloadTask;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1523;
    public static final String NAME = "resumeDownloadTaskForWVA";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        new JsApiResumeDownloadTaskForNative$ResumeDownloadTask(this, t8Var, i16, jSONObject).d();
        h.z(t8Var);
    }
}
