package com.tencent.mm.plugin.appbrand.page;

import android.webkit.DownloadListener;

/* loaded from: classes6.dex */
public class f9 implements DownloadListener {
    public f9(p9 p9Var) {
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "onDownloadStart called, url = %s, mimeType = %s, userAgent = %s", str, str4, str2);
    }
}
