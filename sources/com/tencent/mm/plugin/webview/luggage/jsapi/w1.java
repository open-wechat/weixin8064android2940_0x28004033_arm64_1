package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;

/* loaded from: classes.dex */
public class w1 extends r5 {
    @Override // zc.c
    public String b() {
        return r61.h.NAME;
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
        int iOptInt = bVar.f443392b.f380908c.optInt(gl.d4.COL_ID);
        if (iOptInt <= 0) {
            bVar.c("fail", null);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.e(iOptInt, bVar.f443392b.f380908c.optString("value"), bVar.f443392b.f380908c.optInt("is_report_now") > 0, bVar.f443392b.f380908c.optInt("is_important") > 0);
        bVar.a();
    }
}
