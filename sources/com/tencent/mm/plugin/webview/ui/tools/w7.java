package com.tencent.mm.plugin.webview.ui.tools;

import java.util.Map;

/* loaded from: classes6.dex */
public class w7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176846d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176847e;

    /* renamed from: f */
    public final /* synthetic */ Map f176848f;

    public w7(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, Map map) {
        this.f176846d = webViewUI;
        this.f176847e = mVar;
        this.f176848f = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f176846d;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        webViewUI.setMMSubTitle((String) null);
        gj4.m mVar = this.f176847e;
        if (mVar != null) {
            mVar.q0(this.f176848f);
        }
    }
}
