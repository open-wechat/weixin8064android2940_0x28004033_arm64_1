package com.tencent.mm.plugin.webview.ui.tools;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class l8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f175598d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f175599e;

    /* renamed from: f */
    public final /* synthetic */ String f175600f;

    /* renamed from: g */
    public final /* synthetic */ float f175601g;

    public l8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, float f16) {
        this.f175598d = webViewUI;
        this.f175599e = mVar;
        this.f175600f = str;
        this.f175601g = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f175598d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f175599e) == null) {
            return;
        }
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("postId", this.f175600f);
        map.put("percent", Float.valueOf(this.f175601g));
        com.tencent.mm.sdk.platformtools.x3.h(new gj4.f2(mVar, gj4.x2.c("onPublishHaowanProgress", map, mVar.f247439q, mVar.f247440r)));
    }
}
