package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o1 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "interceptBack";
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
        Object obj;
        if (bVar == null) {
            return;
        }
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("interceptBack", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        int iOptInt = jSONObject.optInt("type");
        boolean zOptBoolean = jSONObject.optBoolean("needIntercept");
        boolean z16 = true;
        if (iOptInt != 1) {
            Object obj2 = (zc.a) bVar.f443391a;
            if (obj2 == null || !(obj2 instanceof zc.k)) {
                return;
            }
            zc.k kVar = (zc.k) obj2;
            pv2.j.f331130d = iOptInt;
            pv2.j.f331127a = zOptBoolean;
            Context context = kVar.f443406d;
            if (context instanceof MMActivity) {
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) context).getSwipeBackLayout().setEnableGesture(!zOptBoolean);
            }
            pv2.j.f331131e = new WeakReference(kVar);
            return;
        }
        jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String strOptString = jSONObject.optString("extInfo");
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            String strOptString2 = jSONObject2.optString("appId");
            String strOptString3 = jSONObject2.optString("actId");
            if (strOptString2 == null || strOptString2.length() == 0) {
                return;
            }
            if (strOptString3 != null && strOptString3.length() != 0) {
                z16 = false;
            }
            if (z16 || (obj = (zc.a) bVar.f443391a) == null || !(obj instanceof zc.k)) {
                return;
            }
            kotlin.jvm.internal.o.d(strOptString2);
            kotlin.jvm.internal.o.d(strOptString3);
            pv2.j.a(strOptString2, strOptString3, zOptBoolean, (zc.k) obj, iOptInt);
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("interceptBack", "extInfo can not cast to JSONObject extInfo = " + strOptString, null);
        }
    }
}
