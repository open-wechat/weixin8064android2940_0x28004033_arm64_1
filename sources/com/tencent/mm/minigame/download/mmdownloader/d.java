package com.tencent.mm.minigame.download.mmdownloader;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1521;
    public static final String NAME = "cancelDownloadTaskForWVA";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.WVA.cancelDownloadTaskForWVA", "invoke", null);
        new JsApiCancelDownloadTaskForWVA$CancelWVATask(this, (c0) lVar, i16, jSONObject).d();
    }
}
