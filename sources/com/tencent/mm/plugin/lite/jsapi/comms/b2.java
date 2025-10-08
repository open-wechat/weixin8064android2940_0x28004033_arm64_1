package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String str2 = (String) rg0.j1.u().d().l(274436, null);
        Boolean boolValueOf = Boolean.valueOf(x8.K0(str2) || "CN".equalsIgnoreCase(str2));
        HashMap map = new HashMap();
        map.put("isRegInChina", boolValueOf);
        this.f134947f.d(new JSONObject(map), false);
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
