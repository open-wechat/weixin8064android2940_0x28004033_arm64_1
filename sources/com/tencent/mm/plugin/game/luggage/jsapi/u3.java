package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import java.util.HashMap;
import java.util.TreeMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class u3 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "reportGameWeb";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        TreeMap treeMap = new TreeMap(new t3(this));
        JSONObject jSONObject = bVar.f443392b.f380908c;
        String strOptString = jSONObject.optString("type");
        boolean zEquals = "1".equals(jSONObject.optString("isReportNow"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportGameWeb", "data is null or not json", null);
            bVar.c("data_is_null", null);
            return;
        }
        if ("1".equals(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportGameWeb", "report web performance, url:%s", ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).s());
            treeMap.put(1000, Boolean.valueOf(zEquals));
            HashMap map = (HashMap) kk4.b0.a(jSONObjectOptJSONObject);
            for (Integer num : map.keySet()) {
                if (!treeMap.containsKey(num)) {
                    treeMap.put(num, map.get(num));
                }
            }
            kk4.b0.b(((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).P(), treeMap);
            bVar.a();
            return;
        }
        if (!"2".equals(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportGameWeb", "type is error. type:%s", strOptString);
            bVar.c("type_not_right", null);
            return;
        }
        treeMap.putAll(((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).K1());
        HashMap map2 = (HashMap) kk4.b0.a(jSONObjectOptJSONObject);
        for (Integer num2 : map2.keySet()) {
            if (!treeMap.containsKey(num2)) {
                treeMap.put(num2, map2.get(num2));
            }
        }
        String strA = kk4.y.a(treeMap);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportGameWeb", "report web runtime. isReportNow:%b, reportData: [%s]", Boolean.valueOf(zEquals), strA);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.e(16145, strA, zEquals, false);
        bVar.a();
    }
}
