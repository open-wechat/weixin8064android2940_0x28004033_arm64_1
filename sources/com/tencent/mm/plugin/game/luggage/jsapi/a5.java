package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI;
import com.tencent.mm.plugin.game.luggage.api.GameAtSomeoneConfig;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class a5 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "showAtSomeoneView";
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
        if (bVar == null) {
            return;
        }
        JSONObject jSONObject = bVar.f443392b.f380908c;
        Context context = ((zc.a) bVar.f443391a).getContext();
        if (jSONObject == null || context == null) {
            bVar.c("invalid_params", null);
            return;
        }
        String strOptString = jSONObject.optString("gamecenterIdentifier");
        String strOptString2 = jSONObject.optString("configDict");
        if (x8.K0(strOptString2) || x8.K0(strOptString)) {
            bVar.c("invalid_params", null);
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString2);
            GameAtSomeoneConfig gameAtSomeoneConfig = new GameAtSomeoneConfig();
            gameAtSomeoneConfig.f131099d = jSONObject2.optString("searchContentText", "");
            gameAtSomeoneConfig.f131100e = jSONObject2.optBoolean("showAtSomeoneView", false);
            gameAtSomeoneConfig.f131101f = jSONObject2.optBoolean("enableAtSomeoneService", false);
            gameAtSomeoneConfig.f131103h = jSONObject2.optString("AtList", "");
            gameAtSomeoneConfig.f131102g = com.tencent.mm.sdk.platformtools.a3.v();
            gameAtSomeoneConfig.f131105m = jSONObject2.optString("atContentId", "");
            gameAtSomeoneConfig.f131106n = jSONObject2.optString("atContext", "");
            gameAtSomeoneConfig.f131107o = jSONObject2.optInt("atLimit", 50);
            gameAtSomeoneConfig.f131108p = jSONObject2.optInt("bottomHeight", 0);
            gameAtSomeoneConfig.f131104i = strOptString;
            Object obj = bVar.f443391a;
            if (obj instanceof zc.k) {
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.luggage.container.LuggagePage");
                Context context2 = ((zc.k) obj).f443406d;
                if (context2 instanceof LuggageGameWebViewUI) {
                    lf0.e eVar = ov2.f.f322624a;
                    LuggageGameWebViewUI ctx = (LuggageGameWebViewUI) context2;
                    kotlin.jvm.internal.o.g(ctx, "ctx");
                    ov2.f.f322628e = gameAtSomeoneConfig;
                    ov2.f.f322627d = gameAtSomeoneConfig.f131102g;
                    ((rd5.t0) rd5.t0.f344539d).B(new ov2.e(ctx, gameAtSomeoneConfig));
                }
            }
            bv2.j jVar = bv2.i.f18240a;
            jVar.f18241a.put(strOptString, new z4(this, bVar, strOptString));
        } catch (JSONException unused) {
            bVar.c("configDict is not json obj", null);
        }
    }
}
