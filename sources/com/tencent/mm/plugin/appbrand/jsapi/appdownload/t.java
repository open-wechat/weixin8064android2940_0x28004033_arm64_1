package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class t extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 655;
    public static final String NAME = "addDownloadTaskForNative";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        new JsApiAddDownloadTaskForNative$AddDownloadTask(this, t8Var, i16, jSONObject).d();
        k.z(t8Var);
    }
}
