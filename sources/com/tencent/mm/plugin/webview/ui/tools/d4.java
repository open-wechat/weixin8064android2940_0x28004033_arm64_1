package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import java.util.List;

/* loaded from: classes.dex */
public class d4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f174031d;

    /* renamed from: e */
    public final /* synthetic */ WebViewDownloadUI f174032e;

    public d4(WebViewDownloadUI webViewDownloadUI, String str) {
        this.f174032e = webViewDownloadUI;
        this.f174031d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        List list = WebViewDownloadUI.K;
        this.f174032e.M6(this.f174031d);
    }
}
