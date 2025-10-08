package com.tencent.mm.plugin.webview.ui.tools;

import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class f8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f174119d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f174120e;

    /* renamed from: f */
    public final /* synthetic */ JSONArray f174121f;

    public f8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, JSONArray jSONArray) {
        this.f174119d = webViewUI;
        this.f174120e = mVar;
        this.f174121f = jSONArray;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f174119d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f174120e) == null) {
            return;
        }
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
            return;
        }
        JSONArray jSONArray = this.f174121f;
        if (jSONArray == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetMsgProofItems fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onGetMsgProofItems success, ready", null);
        HashMap map = new HashMap();
        map.put("msgs", jSONArray);
        com.tencent.mm.sdk.platformtools.x3.h(new gj4.b2(mVar, gj4.x2.c("onGetMsgProofItems", map, mVar.f247439q, mVar.f247440r)));
    }
}
