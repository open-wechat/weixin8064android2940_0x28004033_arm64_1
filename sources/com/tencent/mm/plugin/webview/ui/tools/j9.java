package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class j9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ n7 f174820d;

    public j9(n7 n7Var) {
        this.f174820d = n7Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        menuItem.getItemId();
        ((WebViewUI) this.f174820d.f175795e.get()).f173806x0.U();
        return false;
    }
}
