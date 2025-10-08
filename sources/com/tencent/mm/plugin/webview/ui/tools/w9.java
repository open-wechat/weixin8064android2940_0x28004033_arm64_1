package com.tencent.mm.plugin.webview.ui.tools;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class w9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176851d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176852e;

    /* renamed from: f */
    public final /* synthetic */ String f176853f;

    /* renamed from: g */
    public final /* synthetic */ int f176854g;

    public w9(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, int i16) {
        this.f176851d = webViewUI;
        this.f176852e = mVar;
        this.f176853f = str;
        this.f176854g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f176851d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176852e) == null) {
            return;
        }
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onMediaFileUploadProgress fail, not ready", null);
            return;
        }
        int i16 = this.f176854g;
        Integer numValueOf = Integer.valueOf(i16);
        String str = this.f176853f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onMediaFileUploadProgress, local id : %s, percent : %d", str, numValueOf);
        HashMap map = new HashMap();
        map.put(gl.d4.COL_LOCALID, str);
        map.put("percent", Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.x3.h(new gj4.a0(mVar, gj4.x2.c("onMediaFileUploadProgress", map, mVar.f247439q, mVar.f247440r)));
    }
}
