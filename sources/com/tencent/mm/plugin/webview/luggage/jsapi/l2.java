package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.gs3;
import wq4.hs3;

/* loaded from: classes8.dex */
public class l2 extends s5 {
    @Override // zc.c
    public String b() {
        return "login";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "invoke", null);
        LinkedList linkedList = new LinkedList();
        String strB = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).K.b();
        if (x8.K0(strB)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "appId is null!", null);
            bVar.c("fail", null);
            return;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        gs3 gs3Var = new gs3();
        lVar.f66574a = gs3Var;
        lVar.f66575b = new hs3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/js-login";
        lVar.f66577d = 1029;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        gs3Var.f400242d = strB;
        gs3Var.f400243e = linkedList;
        gs3Var.f400244f = 0;
        gs3Var.f400245g = "";
        gs3Var.f400246h = "";
        gs3Var.f400247i = 0;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new j2(this, bVar, strB));
    }
}
