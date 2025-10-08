package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class v0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ QRCodeIntroductionWebViewUI f176767d;

    public v0(QRCodeIntroductionWebViewUI qRCodeIntroductionWebViewUI) {
        this.f176767d = qRCodeIntroductionWebViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f176767d.finish();
        return true;
    }
}
