package com.tencent.mm.plugin.webview.ui.tools;

import java.util.Map;

/* loaded from: classes6.dex */
public class t7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176719d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176720e;

    /* renamed from: f */
    public final /* synthetic */ Map f176721f;

    public t7(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, Map map) {
        this.f176719d = webViewUI;
        this.f176720e = mVar;
        this.f176721f = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f176719d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176720e) == null) {
            return;
        }
        mVar.p0(this.f176721f);
    }
}
