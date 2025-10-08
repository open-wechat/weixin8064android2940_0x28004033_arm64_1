package com.tencent.mm.app;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final /* synthetic */ class g3$$b implements b {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        JSONObject jSONObject = (JSONObject) obj2;
        Map map = (Map) ((c3) obj).c(true);
        if (map == null) {
            return;
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        } catch (Throwable unused) {
        }
    }
}
