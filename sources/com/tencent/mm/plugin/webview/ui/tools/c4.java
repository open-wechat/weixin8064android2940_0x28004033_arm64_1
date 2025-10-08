package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import java.util.List;

/* loaded from: classes4.dex */
public class c4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewDownloadUI f173980d;

    public c4(WebViewDownloadUI webViewDownloadUI) {
        this.f173980d = webViewDownloadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        List list = WebViewDownloadUI.K;
        this.f173980d.N6();
        return true;
    }
}
