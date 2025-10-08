package com.tencent.mm.app;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final /* synthetic */ class h3$$b implements b {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj2;
        String[] strArr = (String[]) ((c3) obj).c(true);
        if (strArr == null) {
            return;
        }
        try {
            jSONObject.put("lines", strArr.length);
            jSONObject.put("contents", JSONObject.wrap(strArr));
        } catch (JSONException unused) {
        }
    }
}
