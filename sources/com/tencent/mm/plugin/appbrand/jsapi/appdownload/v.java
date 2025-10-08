package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 440;
    public static final String NAME = "addDownloadTaskStraight";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        new JsApiAddDownloadTaskStraight$AddDownloadTaskStraightTask(this, t8Var, i16, jSONObject).d();
        j.z(t8Var);
    }
}
