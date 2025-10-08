package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class cb extends f {
    public static final int CTRL_INDEX = 407;
    public static final String NAME = "private_addContact";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        ((tk0.a0) ((tk0.r) bv4.n0.c(tk0.r.class))).aa(tk0.t.f365132i);
        int iC = C();
        try {
            int i17 = jSONObject.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            String string = jSONObject.getString(gl.d4.COL_USERNAME);
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPrivateAddContact", "username nil", null);
                lVar.a(i16, o("fail:username is nil"));
                return;
            }
            JsApiPrivateAddContact$AddContactRequest jsApiPrivateAddContact$AddContactRequest = new JsApiPrivateAddContact$AddContactRequest();
            jsApiPrivateAddContact$AddContactRequest.f74171d = string;
            jsApiPrivateAddContact$AddContactRequest.f74172e = i17;
            jsApiPrivateAddContact$AddContactRequest.f74173f = iC;
            xa xaVar = new xa(this, lVar, i16);
            Context context = lVar.getContext();
            Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
            AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, jsApiPrivateAddContact$AddContactRequest, xaVar, null);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiPrivateAddContact", "parse exp:%s", e16);
            lVar.a(i16, o("fail:parse exp"));
        }
    }

    public int C() {
        return 1;
    }
}
