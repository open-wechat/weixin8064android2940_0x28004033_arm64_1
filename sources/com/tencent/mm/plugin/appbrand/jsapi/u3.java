package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u3 {
    public u3(kotlin.jvm.internal.i iVar) {
    }

    public final void a(com.tencent.mm.plugin.appbrand.y yVar, List list, String str) {
        boolean z16 = true;
        if (yVar != null && yVar.isRunning()) {
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                return;
            }
            v3 v3Var = new v3();
            if (list != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    h21.b5 b5Var = (h21.b5) it.next();
                    JSONObject jSONObjectOptJSONObject = new JSONObject(b5Var.field_appInfo).optJSONObject("PluginInfo");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    jSONArray.put(jSONObjectOptJSONObject.put("appId", b5Var.field_appId));
                }
                v3Var.s("contactList", jSONArray);
            }
            v3Var.s("callbackId", str);
            v3Var.p(yVar);
            v3Var.m();
        }
    }
}
