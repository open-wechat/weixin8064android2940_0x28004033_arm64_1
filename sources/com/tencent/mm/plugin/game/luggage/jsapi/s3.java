package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class s3 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "reportGamePageTime";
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
        JSONObject jSONObject = bVar.f443392b.f380908c;
        String strOptString = jSONObject.optString("reportId");
        boolean z16 = jSONObject.optInt("reportInstantly", 0) == 1;
        boolean z17 = jSONObject.optInt("reportTimeBegin", 0) == 1;
        String strOptString2 = jSONObject.optString("reportFormatData");
        String strOptString3 = jSONObject.optString("reportTabsFormatData");
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiReportGamePageTime", "reportId is null or nil", null);
            bVar.c("invalid_reportId", null);
            return;
        }
        if (x8.K0(strOptString2) && x8.K0(strOptString3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiReportGamePageTime", "reportFormatData && reportTabsFormatData is null or nil", null);
            bVar.c("invalid_reportFormatData_reportTabsFormatData", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportGamePageTime", "reportGamePageTime, reportId:%s, reportInstantly:%b, reportTimeBegin:%b, reportFormatData:(%s), reportTabsFormatData(%s)", strOptString, Boolean.valueOf(z16), Boolean.valueOf(z17), strOptString2, strOptString3);
        Bundle bundle = new Bundle();
        bundle.putString("game_page_report_id", strOptString);
        bundle.putBoolean("game_page_report_instantly", z16);
        bundle.putBoolean("game_page_report_time_begin", z17);
        bundle.putString("game_page_report_format_data", strOptString2);
        bundle.putString("game_page_report_tabs_format_data", strOptString3);
        ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).E1.f291108f.c(bundle);
        bVar.a();
    }
}
