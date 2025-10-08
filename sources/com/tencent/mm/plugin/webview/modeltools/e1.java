package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

@ve0.a
/* loaded from: classes6.dex */
class e1 implements com.tencent.mm.ipcinvoker.j {
    private e1() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null || x8.K0(iPCString.f64406d)) {
            return;
        }
        iv0.p pVar = new iv0.p();
        try {
            JSONObject jSONObject = new JSONObject(iPCString.f64406d);
            pVar.f272604a = jSONObject.optString("current_musicid", "");
            pVar.f272605b = jSONObject.optString("report_list", "");
        } catch (Exception e16) {
            m2.s("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave, ex = %s", e16.getMessage());
        }
        x3.h(new iv0.c(pVar));
    }
}
