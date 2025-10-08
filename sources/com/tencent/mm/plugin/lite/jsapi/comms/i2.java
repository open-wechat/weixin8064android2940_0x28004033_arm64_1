package com.tencent.mm.plugin.lite.jsapi.comms;

import android.os.Looper;
import java.util.HashMap;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class i2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        long jC = Looper.getMainLooper().isCurrentThread() ? kc.c() : kc.b();
        if (jC == -1) {
            this.f134947f.a("getServerTime error");
            return;
        }
        HashMap map = new HashMap();
        map.put("serverTime", Long.valueOf(jC));
        this.f134947f.d(new JSONObject(map), false);
    }
}
