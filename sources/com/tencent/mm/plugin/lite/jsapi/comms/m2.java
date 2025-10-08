package com.tencent.mm.plugin.lite.jsapi.comms;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        HashMap map = new HashMap();
        map.put("uin", rg0.j1.b().j());
        this.f134947f.d(new JSONObject(map), false);
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
