package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes.dex */
public class b4 extends s5 {
    @Override // zc.c
    public String b() {
        return "setCloseWindowConfirmDialogInfo";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetCloseWindowConfirmDialogInfo", "invoke", null);
        Boolean boolValueOf = Boolean.valueOf(bVar.f443392b.f380908c.optBoolean(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH));
        String strOptString = bVar.f443392b.f380908c.optString("title_cn");
        String strOptString2 = bVar.f443392b.f380908c.optString("title_eng");
        String strOptString3 = bVar.f443392b.f380908c.optString("ok_cn");
        String strOptString4 = bVar.f443392b.f380908c.optString("ok_eng");
        String strOptString5 = bVar.f443392b.f380908c.optString("cancel_cn");
        String strOptString6 = bVar.f443392b.f380908c.optString("cancel_eng");
        com.tencent.mm.plugin.webview.luggage.y1 y1Var = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f172155t;
        if (y1Var == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("close_window_confirm_dialog_switch", boolValueOf.booleanValue());
        bundle.putString("close_window_confirm_dialog_title_cn", strOptString);
        bundle.putString("close_window_confirm_dialog_title_eng", strOptString2);
        bundle.putString("close_window_confirm_dialog_ok_cn", strOptString3);
        bundle.putString("close_window_confirm_dialog_ok_eng", strOptString4);
        bundle.putString("close_window_confirm_dialog_cancel_cn", strOptString5);
        bundle.putString("close_window_confirm_dialog_cancel_eng", strOptString6);
        y1Var.setCloseWindowConfirmInfo(bundle);
        bVar.a();
    }
}
