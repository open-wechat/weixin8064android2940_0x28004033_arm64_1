package com.tencent.mm.plugin.appbrand.jsapi.emoji;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;
import vj.c0;

/* loaded from: classes.dex */
public class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1268;
    public static final String NAME = "openStickerSetView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.JsApiOpenStickerSetView", "data:%s", jSONObject);
        String strOptString = jSONObject.optString("productId");
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.JsApiOpenStickerSetView", "productId is empty", null);
            t8Var.a(i16, o("fail:invalid data"));
            return;
        }
        if (strOptString == null) {
            strOptString = "";
        }
        c0 c0Var = new c0(strOptString);
        c0Var.f383223f = 26;
        c0Var.f383170a = 42;
        m2.j("MicroMsg.JsApiOpenStickerSetView", "start EmojiStoreDetailUI", null);
        p6 p6Var = (p6) n0.c(p6.class);
        if (p6Var == null) {
            m2.e("MicroMsg.JsApiOpenStickerSetView", "emoticon liteapp service not found", null);
            t8Var.a(i16, o("fail:internal error"));
            return;
        }
        ((t3) p6Var).aa(t8Var.p0(), c0Var);
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        String str2 = str != null ? str : "";
        String str3 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        t8Var.a(i16, u(str2, jSONObject2));
    }
}
