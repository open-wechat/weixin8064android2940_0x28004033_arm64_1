package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import java.util.Iterator;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public class m1 extends s5 {
    @Override // zc.c
    public String b() {
        return "hideMenuItems";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHideMenuItems", "invokeInOwn", null);
        JSONArray jSONArrayOptJSONArray = bVar.f443392b.f380908c.optJSONArray("menuList");
        if (jSONArrayOptJSONArray == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHideMenuItems", "data is null", null);
            bVar.c("invalid_data", null);
            return;
        }
        com.tencent.mm.plugin.webview.luggage.y1 y1Var = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f172155t;
        if (y1Var != null) {
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                com.tencent.mm.plugin.webview.luggage.menu.y menuHelp = y1Var.getMenuHelp();
                String strOptString = jSONArrayOptJSONArray.optString(i16);
                Iterator it = menuHelp.f172537a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        com.tencent.mm.plugin.webview.luggage.menu.z zVar = (com.tencent.mm.plugin.webview.luggage.menu.z) it.next();
                        if (zVar.f172540b.equals(strOptString)) {
                            if (!zVar.f172542d) {
                                zVar.f172541c = true;
                            }
                        }
                    }
                }
            }
        }
        bVar.a();
    }
}
