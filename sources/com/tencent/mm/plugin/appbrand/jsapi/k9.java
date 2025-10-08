package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCString;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k9 extends f {
    private static final int CTRL_INDEX = 1502;
    private static final String NAME = "openOfficialAccountChat";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject data, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenOfficialAccountChat", "invoke ", data);
        if (c0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiOpenOfficialAccountChat", "openOfficialAccountChat fail, env is null", null);
            return;
        }
        String strOptString = data.optString(gl.d4.COL_USERNAME);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCString(strOptString), i9.class, new j9(c0Var, i16, this, strOptString));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiOpenOfficialAccountChat", "openOfficialAccountChat fail, username is empty", null);
        String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 101);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i16, u(str, jSONObject));
    }
}
