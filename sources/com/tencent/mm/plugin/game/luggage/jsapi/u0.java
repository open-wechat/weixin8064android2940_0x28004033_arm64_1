package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u0 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "getPageStatus";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) throws JSONException {
        if (bVar == null) {
            return;
        }
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("getPageStatus", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("pageShow", ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).f131536z1);
        bVar.e(jSONObject2);
        if (jSONObject.optBoolean("needReport")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clientReportDict");
            if (jSONObjectOptJSONObject == null) {
                com.tencent.mm.sdk.platformtools.m2.e("getPageStatus", "clientReportDict is null", null);
                return;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("logId", 27792);
            IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, new IPCInteger(iOptInt), t0.class);
            if (!(iPCBoolean == null ? true : iPCBoolean.f64400d)) {
                com.tencent.mm.sdk.platformtools.m2.e("getPageStatus", "gamelog.jsapi, getPageStatus , logId = " + iOptInt + "  not exist in globalConfig FrontEndReport", null);
                return;
            }
            String strOptString = jSONObjectOptJSONObject.optString("reportStr", "");
            String strOptString2 = jSONObjectOptJSONObject.optString("timePlaceHolderKey", "");
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("isTimeMillSecond", false);
            if (!(strOptString == null || strOptString.length() == 0)) {
                if (!(strOptString2 == null || strOptString2.length() == 0)) {
                    zc.d dVar = bVar.f443391a;
                    long jCurrentTimeMillis = ((com.tencent.mm.plugin.game.luggage.page.x0) dVar).f131536z1 ? (((com.tencent.mm.plugin.game.luggage.page.x0) dVar).H1 + System.currentTimeMillis()) - ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).G1 : ((com.tencent.mm.plugin.game.luggage.page.x0) dVar).H1;
                    if (!zOptBoolean) {
                        jCurrentTimeMillis /= 1000;
                    }
                    nv2.b bVar2 = nv2.b.f314801a;
                    kotlin.jvm.internal.o.d(strOptString2);
                    kotlin.jvm.internal.o.d(strOptString);
                    if (strOptString2.length() == 0) {
                        return;
                    }
                    if (strOptString.length() == 0) {
                        return;
                    }
                    String strR = wk5.i0.r(strOptString, strOptString2, String.valueOf(jCurrentTimeMillis), false);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GamePageTimeReport", "gamelog.report, logId = " + iOptInt + ", reportNow, reportDuration:" + jCurrentTimeMillis + ", reportContent = " + strR, null);
                    ql3.f.INSTANCE.e(iOptInt, strR, true, false);
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("getPageStatus", "gamelog.jsapi, getPageStatus , reportStr or timePlaceHolderKey is null", null);
        }
    }
}
