package com.tencent.mm.plugin.appbrand.jsapi.profile;

import bv4.n0;
import com.tencent.mm.protocal.protobuf.GetProfileInfoResponse;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import org.json.JSONObject;
import wq4.ac3;

/* loaded from: classes6.dex */
public final class l extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1191;
    public static final String NAME = "operateWxappCGI";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        JSONObject jSONObject2;
        if (lVar == null) {
            return;
        }
        JSONObject jSONObject3 = jSONObject != null ? jSONObject.getJSONObject("cgiInfo") : null;
        if (jSONObject3 == null) {
            return;
        }
        int iOptInt = jSONObject3.optInt("uiCgi");
        if (iOptInt != 2921) {
            m2.j("MicroMsg.operateWxappCGI", "No match cgi to perform, cgiId: %d", Integer.valueOf(iOptInt));
            return;
        }
        m2.j("MicroMsg.operateWxappCGI", "perform handleGetProfileInfo, cgiId: %d", Integer.valueOf(iOptInt));
        String strOptString = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("cgiInfo")) == null) ? null : jSONObject2.optString("uri");
        JSONObject jSONObject4 = jSONObject != null ? jSONObject.getJSONObject("reqData") : null;
        ac3 ac3Var = new ac3();
        ac3Var.f394627d = jSONObject4 != null ? jSONObject4.optString(d4.COL_USERNAME) : null;
        ac3Var.f394628e = k2.f(lVar.getF139119d());
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66577d = 2921;
        lVar2.f66576c = strOptString;
        lVar2.f66575b = new GetProfileInfoResponse();
        lVar2.f66574a = ac3Var;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar2.a(), new k(lVar, i16, this));
    }
}
