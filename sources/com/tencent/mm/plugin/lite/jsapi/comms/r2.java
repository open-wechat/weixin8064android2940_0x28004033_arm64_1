package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class r2 implements yr.a4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f135162a;

    public r2(v2 v2Var) {
        this.f135162a = v2Var;
    }

    @Override // yr.a4
    public void a(String str, String str2) throws JSONException, NumberFormatException {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject jSONObject2 = jSONObject.getJSONObject("target");
            String string = jSONObject2.getString("type");
            qc.c cVar = this.f135162a.f134946e;
            long j16 = cVar.f335423a;
            long j17 = cVar.f335425c;
            if (!string.equals(oa.b.SOURCE) && string.equals("liteapp")) {
                String[] strArrSplit = jSONObject2.optString(gl.d4.COL_ID).split("_");
                if (strArrSplit.length == 2) {
                    j16 = Long.parseLong(strArrSplit[0]);
                    j17 = Long.parseLong(strArrSplit[1]);
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("type", "waapp");
            jSONObject3.put(gl.d4.COL_ID, str);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(oa.b.SOURCE, jSONObject3);
            jSONObject4.put("data", jSONObject.getJSONObject("data"));
            LiteAppCenter.publishGlobalEvent(j16, j17, "app.postmessage", jSONObject4);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiLaunchMiniProgram", e16.toString(), null);
        }
    }
}
