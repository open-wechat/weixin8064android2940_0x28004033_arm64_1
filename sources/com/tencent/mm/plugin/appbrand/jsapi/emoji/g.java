package com.tencent.mm.plugin.appbrand.jsapi.emoji;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;
import vj.a0;
import wq4.fa0;

/* loaded from: classes.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1270;
    public static final String NAME = "openStickerIPView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.JsApiOpenStickerIPView", "data:%s", jSONObject);
        String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString2 = jSONObject.optString("desc");
        String strOptString3 = jSONObject.optString("iconUrl");
        String strOptString4 = jSONObject.optString("setKey");
        if (x8.K0(strOptString4)) {
            m2.e("MicroMsg.JsApiOpenStickerIPView", "setKey is empty", null);
            t8Var.a(i16, o("fail:invalid data"));
            return;
        }
        fa0 fa0Var = new fa0();
        fa0Var.f398914d = strOptString4;
        fa0Var.f398916f = strOptString;
        fa0Var.f398917g = strOptString2;
        fa0Var.f398915e = strOptString3;
        a0 a0Var = new a0(fa0Var);
        a0Var.f383170a = 42;
        a0Var.f383127h = 58;
        p6 p6Var = (p6) n0.c(p6.class);
        if (p6Var == null) {
            m2.e("MicroMsg.JsApiOpenStickerIPView", "unable to get emoticon liteapp feature service", null);
        } else {
            ((t3) p6Var).aa(t8Var.p0(), a0Var);
        }
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        t8Var.a(i16, u(str, jSONObject2));
    }
}
