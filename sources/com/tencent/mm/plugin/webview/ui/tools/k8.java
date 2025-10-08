package com.tencent.mm.plugin.webview.ui.tools;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class k8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f175548d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f175549e;

    /* renamed from: f */
    public final /* synthetic */ String f175550f;

    /* renamed from: g */
    public final /* synthetic */ int f175551g;

    public k8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, int i16) {
        this.f175548d = webViewUI;
        this.f175549e = mVar;
        this.f175550f = str;
        this.f175551g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f175548d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f175549e) == null) {
            return;
        }
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("postId", this.f175550f);
        map.put("result", Integer.valueOf(this.f175551g));
        com.tencent.mm.sdk.platformtools.x3.h(new gj4.d2(mVar, gj4.x2.c("onPublishHaowanEnd", map, mVar.f247439q, mVar.f247440r)));
    }
}
