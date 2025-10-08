package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g0 implements es2.x {
    public g0(r0 r0Var) {
    }

    @Override // es2.x
    public void H0(fs2.u uVar) throws JSONException {
        p0 p0Var = (p0) uVar.f233126a;
        m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "historySearchResultListener ret %d, webViewId %s", Integer.valueOf(uVar.f233128c), Integer.valueOf(p0Var.f171584s));
        if (uVar.f233128c == 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ret", 0);
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray();
                for (fs2.w wVar : uVar.f233130e) {
                    if (wVar.f233148h != null) {
                        JSONObject jSONObject2 = new JSONObject(wVar.f233148h);
                        jSONObject2.put("timeStamp", wVar.f233146f);
                        jSONArray2.put(jSONObject2);
                    }
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("items", jSONArray2);
                jSONArray.put(jSONObject3);
                jSONObject.put("data", jSONArray);
            } catch (Exception unused) {
            }
            x3.h(new f0(this, p0Var, jSONObject));
        }
    }
}
