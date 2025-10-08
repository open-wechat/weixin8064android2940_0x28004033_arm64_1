package com.tencent.mm.app;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final /* synthetic */ class f3$$a implements b {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj2;
        String str2 = (String) ((c3) obj).c(true);
        if (str2 == null) {
            return;
        }
        try {
            jSONObject.put("contents", JSONObject.wrap(str2.split("\n")));
        } catch (JSONException unused) {
        }
    }
}
