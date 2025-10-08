package com.tencent.mm.plugin.webview.ui.tools;

import java.util.List;

/* loaded from: classes9.dex */
public class j4 implements yi4.e {

    /* renamed from: a */
    public final /* synthetic */ String f174807a;

    /* renamed from: b */
    public final /* synthetic */ WebViewDownloadUI f174808b;

    public j4(WebViewDownloadUI webViewDownloadUI, String str) {
        this.f174808b = webViewDownloadUI;
        this.f174807a = str;
    }

    public void a(String str, int i16, int i17, String str2) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewDownloadUI", "getDownloadAppInfo onFailed appId: %s, errType: %s, errCode: %s, errMsg: %s", this.f174807a, Integer.valueOf(i16), Integer.valueOf(i17), str2);
        List list = WebViewDownloadUI.K;
        this.f174808b.Q6("download failed");
    }
}
