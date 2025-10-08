package com.tencent.mm.plugin.lite.jsapi.comms;

import java.util.ArrayList;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/i0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class i0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("md5s") : null;
        String strOptString = jSONObject != null ? jSONObject.optString("pid") : null;
        if (strOptString == null || jSONArrayOptJSONArray == null) {
            this.f134947f.a("emoticonGetDesc:fail_missing arguments");
            return;
        }
        ArrayList arrayList = new ArrayList();
        ys4.c.d(jSONArrayOptJSONArray, new g0(arrayList));
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new h0(strOptString, arrayList, this, null), 3, null);
    }
}
