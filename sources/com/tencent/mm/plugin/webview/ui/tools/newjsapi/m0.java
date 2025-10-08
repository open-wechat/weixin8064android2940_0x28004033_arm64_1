package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f176214d = new m0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("itemList");
        boolean z16 = str == null || str.length() == 0;
        gj4.g gVar = env.f247399d;
        if (z16) {
            gVar.c(msg.f247558c, "downloadPageDataForFastLoad:fail invalid itemList", null);
            return true;
        }
        JSONArray jSONArray = new JSONArray(str);
        int length = jSONArray.length();
        boolean z17 = false;
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
            if (jSONObjectOptJSONObject == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiDownloadPageDataForFastLoad", "downloadPageDataForFastLoad invalid item index: " + i16, null);
            } else {
                String strOptString = jSONObjectOptJSONObject.optString("url");
                int iOptInt = jSONObjectOptJSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("item_show_type", -1);
                String strOptString2 = jSONObjectOptJSONObject.optString("brand_user_name");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDownloadPageDataForFastLoad", "downloadPageDataForFastLoad itemShowType: " + iOptInt2 + ", openScene: " + iOptInt + ", url: %s", strOptString);
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
                if (com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(iOptInt)) {
                    kotlin.jvm.internal.o.d(strOptString);
                    if (strOptString.length() > 0) {
                        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).c(strOptString, iOptInt2, iOptInt, strOptString2, new Object[0]);
                        z17 = true;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiDownloadPageDataForFastLoad", "downloadPageDataForFastLoad can not preload openScene: %d", Integer.valueOf(iOptInt));
                }
            }
        }
        if (z17) {
            gVar.c(msg.f247558c, "downloadPageDataForFastLoad:ok", null);
        } else {
            gVar.c(msg.f247558c, "downloadPageDataForFastLoad:fail not valid url", null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.coverview.n.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "downloadPageDataForFastLoad";
    }
}
