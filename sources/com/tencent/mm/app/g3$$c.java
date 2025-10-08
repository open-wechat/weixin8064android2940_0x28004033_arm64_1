package com.tencent.mm.app;

import android.util.Pair;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final /* synthetic */ class g3$$c implements b {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        JSONObject jSONObject = (JSONObject) obj2;
        List<Pair> list = (List) ((c3) obj).c(true);
        if (list == null) {
            return;
        }
        try {
            for (Pair pair : list) {
                jSONObject.put((String) pair.first, pair.second);
            }
        } catch (Throwable unused) {
        }
    }
}
