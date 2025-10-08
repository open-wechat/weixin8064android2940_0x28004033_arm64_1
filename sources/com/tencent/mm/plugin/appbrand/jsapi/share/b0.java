package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class b0 extends y {
    public static final int CTRL_INDEX = 589;
    public static final String NAME = "shareAppMessageForFakeNative";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public q C() {
        return new a0();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public void D(Intent intent, q qVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageForFakeNative", "fillIntentForForwardToWeWorkWhenSelectContactsIfNeed, forbid", null);
        intent.putExtra("selectionconversationui_forbid_send_to_wework", true);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public void E(Intent intent, q qVar) {
        super.E(intent, (a0) qVar);
        intent.putExtra("select_is_ret", false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public void G(SendAppMessageTask sendAppMessageTask, String str, String str2, boolean z16, com.tencent.mm.plugin.appbrand.service.c0 c0Var, q qVar) {
        a0 a0Var = (a0) qVar;
        super.G(sendAppMessageTask, str, str2, z16, c0Var, a0Var);
        if (sendAppMessageTask.B == 1) {
            sendAppMessageTask.B = 2;
            sendAppMessageTask.C = a0Var.P;
            sendAppMessageTask.A = a0Var.Q;
        }
        sendAppMessageTask.D = a0Var.R;
        sendAppMessageTask.E = a0Var.S;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public Map H(q qVar, SendAppMessageTask sendAppMessageTask, String str) throws JSONException {
        Map mapH = super.H((a0) qVar, sendAppMessageTask, str);
        if (mapH == null) {
            mapH = new HashMap(1);
        }
        mapH.put("shareUsrs", x8.P1(str.split(",")));
        return mapH;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public a0 F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject) {
        a0 a0Var = (a0) super.F(c0Var, jSONObject);
        int iOptInt = jSONObject.optInt("bizType", 2);
        a0Var.P = iOptInt;
        if (!rn0.o.b(iOptInt)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareAppMessageForFakeNative", "share app message fail, biz is invalid.", null);
            throw new p("biz is invalid");
        }
        String strOptString = jSONObject.optString("defaultHintUrl");
        if (x8.K0(strOptString)) {
            strOptString = l9.b(c0Var.getAppId());
        }
        a0Var.A = strOptString;
        a0Var.Q = jSONObject.optString("tailLang", "");
        a0Var.R = jSONObject.optString("bizSourceName", "");
        a0Var.S = jSONObject.optString("bizSourceIconUrl", "");
        a0Var.I.put("biz", Integer.valueOf(a0Var.P));
        a0Var.I.put("tail_lang", a0Var.Q);
        a0Var.I.put("icon_url", a0Var.f78321c.f258268f);
        a0Var.I.put("nickname", a0Var.f78321c.f258266d);
        return a0Var;
    }
}
