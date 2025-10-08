package com.tencent.mm.app;

import org.json.JSONObject;

/* loaded from: classes11.dex */
public final /* synthetic */ class b3$$a implements b {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        JSONObject jSONObject = (JSONObject) obj2;
        try {
            g4 g4Var = (g4) ((c3) obj).c(true);
            if (g4Var == null) {
                return;
            }
            jSONObject.put("threadCount", g4Var.f50795a);
            jSONObject.put("threadInfo", g4Var.f50796b);
        } catch (Throwable unused) {
        }
    }
}
