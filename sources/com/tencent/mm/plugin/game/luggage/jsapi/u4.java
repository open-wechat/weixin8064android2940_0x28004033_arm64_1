package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class u4 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "setGameData";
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
        String strB;
        zc.b bVar2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetGameData", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetGameData", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        zc.a aVar = (zc.a) bVar.f443391a;
        boolean z16 = aVar instanceof com.tencent.mm.plugin.game.luggage.page.x0;
        if (z16) {
            com.tencent.mm.plugin.game.luggage.page.x0 x0Var = (com.tencent.mm.plugin.game.luggage.page.x0) aVar;
            strB = x0Var.K.b();
            if (x8.K0(strB)) {
                String strS = x0Var.s();
                if (strS == null) {
                    strS = "";
                }
                Uri uri = Uri.parse(strS);
                if (uri.getHost() == null || !uri.getHost().equals(w9.a(R.string.fxy))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetGameData", "appId is null", null);
                    bVar.c("appid_null", null);
                    return;
                }
                strB = "wx62d9035fd4fd2059";
            }
        } else {
            strB = "wx62d9035fd4fd2059";
        }
        String strOptString = jSONObject.optString("key");
        String strOptString2 = jSONObject.optString("value");
        String strOptString3 = jSONObject.optString("weight", "1");
        String strOptString4 = jSONObject.optString("expireTime");
        boolean zOptBoolean = jSONObject.optBoolean("autoClean", true);
        boolean zOptBoolean2 = jSONObject.optBoolean("pageCache", false);
        if (x8.K0(strOptString) || x8.K0(strOptString2) || strOptString.length() > 80) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetGameData", "key or value is invalid", null);
            bVar.c("null_key", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("appId", strB);
        bundle.putString("key", strOptString);
        bundle.putString("weight", strOptString3);
        bundle.putString("expireTime", strOptString4);
        bundle.putBoolean("autoClean", zOptBoolean);
        xi4.c.c().getClass();
        long length = strOptString.getBytes().length + strOptString2.getBytes().length;
        bundle.putLong("storeSize", length);
        if (length <= 204800 && !zOptBoolean2) {
            bundle.putString("value", strOptString2);
        }
        if (!zOptBoolean2) {
            bVar2 = bVar;
        } else if (z16) {
            boolean z17 = ((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).aa(iw1.d0.clicfg_game_open_page_cache, 0) == 1;
            boolean z18 = ((com.tencent.mm.plugin.game.luggage.page.x0) aVar).S().f25360p;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetGameData", "isOpenPageCache:%b, allowSetPageCache:%b", Boolean.valueOf(z17), Boolean.valueOf(z18));
            if (!z17) {
                bVar.c("close_page_cache", null);
                return;
            }
            bVar2 = bVar;
            if (!z18) {
                bVar2.c("ban_set_page_cache", null);
                return;
            }
        } else {
            bVar2 = bVar;
            bVar2.c("ban_set_page_cache", null);
        }
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, t4.class, new s4(this, strOptString2, bVar2));
    }
}
