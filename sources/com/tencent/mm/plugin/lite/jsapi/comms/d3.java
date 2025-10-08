package com.tencent.mm.plugin.lite.jsapi.comms;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d3 implements xj.j {

    /* renamed from: a */
    public final /* synthetic */ e3 f135019a;

    public d3(e3 e3Var) {
        this.f135019a = e3Var;
    }

    @Override // xj.j
    public void a(boolean z16, String str, JSONObject jSONObject) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiOpenBizTimelinePublish", "Success: " + z16 + ", Error: " + str, null);
        e3 e3Var = this.f135019a;
        if (!z16) {
            qc.c cVar = e3Var.f134946e;
            if (str == null) {
                str = "";
            }
            cVar.b(str);
            return;
        }
        if (jSONObject != null) {
            if (str != null) {
                try {
                    jSONObject.put("errorMessage", str);
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("LiteAppJsApiOpenBizTimelinePublish", e16, "", new Object[0]);
                }
            }
            e3Var.f134946e.f(jSONObject, false);
            return;
        }
        qc.c cVar2 = e3Var.f134946e;
        if (str == null) {
            str = "";
        }
        cVar2.getClass();
        HashMap map = new HashMap();
        map.put("msg", str);
        cVar2.e(map);
    }
}
