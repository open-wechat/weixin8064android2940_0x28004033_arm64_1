package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.widget.LinearLayout;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k1 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "hideAllTopRightBtns";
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
        com.tencent.mm.sdk.platformtools.m2.j("hideAllTopRightBtns", "invokeInOwn", null);
        if (bVar == null) {
            return;
        }
        JSONObject jSONObject = bVar.f443392b.f380908c;
        final boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("hide", false) : false;
        zc.a aVar = (zc.a) bVar.f443391a;
        if (!(aVar instanceof com.tencent.mm.plugin.webview.luggage.e0)) {
            bVar.c("fail", null);
            return;
        }
        final com.tencent.mm.plugin.webview.luggage.y1 y1Var = ((com.tencent.mm.plugin.webview.luggage.e0) aVar).f172155t;
        y1Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.webview.luggage.y1$$a
            @Override // java.lang.Runnable
            public final void run() {
                LinearLayout linearLayout;
                y1 y1Var2 = y1Var;
                if (y1Var2.f172661e == null || (linearLayout = y1Var2.f172668o) == null) {
                    return;
                }
                if (zOptBoolean) {
                    linearLayout.setVisibility(8);
                } else {
                    linearLayout.setVisibility(0);
                }
            }
        });
        bVar.a();
    }
}
