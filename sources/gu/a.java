package gu;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import gf5.v4;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes7.dex */
public final class a extends bv4.w implements sj1.v {
    public void aa(v4 v4Var, JSONObject extraData, Context context) {
        String string;
        int i16;
        kotlin.jvm.internal.o.g(extraData, "extraData");
        if (v4Var == null) {
            return;
        }
        r rVar = r.f256012a;
        Context context2 = context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context;
        kotlin.jvm.internal.o.d(context2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsFlutterHelper", "onWebViewClick = %d", Long.valueOf(jCurrentTimeMillis));
        Intent intent = new Intent();
        intent.putExtra("message_id", v4Var.getMsgId());
        intent.putExtra("srcUsername", v4Var.b());
        boolean[] zArr = v4Var.f245247r;
        intent.putExtra("srcDisplayname", zArr[8] ? v4Var.f245243n : "");
        intent.putExtra("geta8key_username", v4Var.b());
        intent.putExtra("geta8key_scene", 56);
        intent.putExtra(com.tencent.mm.ui.x2.f199141j, v4Var.f245241i);
        intent.putExtra("start_activity_time", jCurrentTimeMillis);
        Bundle bundle = new Bundle();
        boolean z16 = true;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(v4Var.b(), true);
        bundle.putInt("snsWebSource", (d3VarN == null || !d3VarN.o2()) ? 0 : 4);
        intent.putExtra("msg_id", v4Var.getMsgId());
        intent.putExtra("msg_talker", "talker-ignore");
        intent.putExtra("KPublisherId", "msg_" + v4Var.getMsgId());
        intent.putExtra("pre_username", v4Var.b());
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e16);
        }
        int i17 = extraData.has("posInCard") ? extraData.getInt("posInCard") : -1;
        intent.putExtra("prePublishId", "msg_" + v4Var.getMsgId());
        intent.putExtra("preUsername", v4Var.b());
        intent.putExtra("preChatName", v4Var.b());
        intent.putExtra("preChatTYPE", 7);
        intent.putExtra("preMsgIndex", i17);
        Bundle bundle2 = new Bundle();
        bundle2.putString("share_report_pre_msg_url", v4Var.getUrl());
        bundle2.putString("share_report_pre_msg_title", zArr[9] ? v4Var.f245244o : "");
        bundle2.putString("share_report_pre_msg_icon_url", zArr[10] ? v4Var.f245245p : "");
        bundle2.putString("share_report_pre_msg_appid", "");
        bundle2.putInt("share_report_from_scene", 5);
        bundle2.putString("share_report_biz_username", v4Var.b());
        intent.putExtras(bundle2);
        intent.putExtra("jsapiargs", bundle);
        intent.putExtra("message_index", i17);
        intent.putExtra("from_scence", 1);
        intent.putExtra("mode", 1);
        try {
            string = extraData.has("rankSessionId") ? extraData.getString("rankSessionId") : null;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
            string = null;
        }
        try {
            if (!extraData.has("pos")) {
                z16 = false;
            }
            i16 = z16 ? extraData.getInt("pos") : -1;
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e18);
            i16 = -1;
        }
        int i18 = v4Var.f245238f == 288 ? 5 : -1;
        String url = v4Var.getUrl();
        kotlin.jvm.internal.o.d(url);
        String strC = rn0.f0.c(url, v4Var.f245238f, v4Var.f245239g, (int) (jCurrentTimeMillis / 1000), null, "", i16, i18, string, "", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsFlutterHelper", "openUrl:%s", strC);
        intent.putExtra("rawUrl", strC);
        intent.putExtra("webpageTitle", zArr[9] ? v4Var.f245244o : "");
        intent.putExtra("thumbUrl", zArr[10] ? v4Var.f245245p : "");
        intent.addFlags(536870912);
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).M(context2, strC, v4Var.f245241i, true, v4Var.f245238f, v4Var.f245239g, intent)) {
            return;
        }
        oq4.l.j(context2, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
