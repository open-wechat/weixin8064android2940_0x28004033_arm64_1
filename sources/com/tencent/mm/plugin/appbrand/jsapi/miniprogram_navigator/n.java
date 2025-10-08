package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 252;
    public static final String NAME = "navigateBackMiniProgram";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, JSONObject jSONObject, int i16) {
        c0Var.p(new m(this, c0Var, jSONObject.optJSONObject(WxaLiteAppInfo.KEY_EXTRA_DATA), jSONObject.optJSONObject("privateExtraData"), i16));
    }
}
