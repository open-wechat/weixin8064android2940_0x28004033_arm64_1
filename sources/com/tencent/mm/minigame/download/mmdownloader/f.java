package com.tencent.mm.minigame.download.mmdownloader;

import com.tencent.mm.plugin.appbrand.jsapi.appdownload.JsApiQueryDownloadTaskForNative$QueryDownloadTask;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1525;
    public static final String NAME = "queryDownloadTaskForWVA";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        new JsApiQueryDownloadTaskForNative$QueryDownloadTask(this, t8Var, i16, jSONObject).d();
        h.z(t8Var);
    }
}
