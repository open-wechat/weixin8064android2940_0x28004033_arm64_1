package com.tencent.mm.plugin.webview.ui.tools;

import android.os.RemoteException;
import android.view.MenuItem;

/* loaded from: classes6.dex */
public class ma implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f175641d;

    public ma(WebViewUI webViewUI) {
        this.f175641d = webViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WebViewUI webViewUI = this.f175641d;
        try {
            webViewUI.b8(webViewUI.B1.jd(null), null, false);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewUI", e16, "[oneliang]feedback exception:%s", e16.getMessage());
        }
        return false;
    }
}
