package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m3 extends r5 {
    @Override // zc.c
    public String b() {
        return "reportIDKey";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        JSONArray jSONArrayOptJSONArray = bVar.f443392b.f380908c.optJSONArray("idKeyDataInfo");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiReportIDKey", "idkey data is null", null);
            bVar.c("invaild_parms", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
            IDKey iDKey = new IDKey();
            iDKey.SetID(x8.O(jSONObjectOptJSONObject.optString(gl.d4.COL_ID), 0));
            iDKey.SetKey(x8.O(jSONObjectOptJSONObject.optString("key"), 0));
            iDKey.SetValue(x8.O(jSONObjectOptJSONObject.optString("value"), 0));
            arrayList.add(iDKey);
        }
        if (arrayList.size() > 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, true, false);
        }
        bVar.a();
    }
}
