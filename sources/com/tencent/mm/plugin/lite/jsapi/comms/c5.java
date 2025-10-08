package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c5 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        try {
            String string = jSONObject.has("url") ? jSONObject.getString("url") : null;
            if (string == null) {
                string = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).vb(str);
            }
            if (string != null && !string.isEmpty()) {
                com.tencent.mm.plugin.lite.storage.e eVarU = com.tencent.mm.plugin.lite.logic.z0.r().u(string);
                if (eVarU == null) {
                    this.f134947f.a("auth info is not existed");
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(eVarU.field_headerMap);
                Iterator<String> itKeys = jSONObject2.keys();
                HashMap map = new HashMap();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.getString(next));
                }
                JSONObject jSONObject3 = new JSONObject(eVarU.field_paramMap);
                Iterator<String> itKeys2 = jSONObject3.keys();
                HashMap map2 = new HashMap();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    map2.put(next2, jSONObject3.getString(next2));
                }
                LiteAppCenter.setAuthInfo(str, eVarU.field_param, map, map2, z16);
                jSONObject3.put(gl.d4.COL_UPDATETIME, eVarU.field_updateTime);
                this.f134947f.d(jSONObject3, false);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.s("LiteAppJsApiSession", "get authurl fail", null);
            this.f134947f.a("get authUrl fail, please make sure config authUrl in config file");
        } catch (Exception unused) {
            this.f134947f.a("exception");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 0;
    }
}
