package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import org.json.JSONArray;
import wq4.cs3;
import wq4.ds3;

/* loaded from: classes8.dex */
public class s extends s5 {
    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.auth.o1.NAME;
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "invokeInOwn", null);
        JSONArray jSONArrayOptJSONArray = bVar.f443392b.f380908c.optJSONArray("scope");
        if (jSONArrayOptJSONArray == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "scope is null!", null);
            bVar.c("fail", null);
            return;
        }
        String strB = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).K.b();
        if (x8.K0(strB)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "appId is null!", null);
            bVar.c("fail", null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
            linkedList.add(jSONArrayOptJSONArray.optString(i16));
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        cs3 cs3Var = new cs3();
        lVar.f66574a = cs3Var;
        lVar.f66575b = new ds3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/js-authorize";
        lVar.f66577d = 1157;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        cs3Var.f396740d = strB;
        cs3Var.f396741e = linkedList;
        cs3Var.f396742f = 0;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new q(this, bVar, strB));
    }
}
