package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class i9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ n7 f174790d;

    public i9(n7 n7Var) {
        this.f174790d = n7Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        menuItem.getItemId();
        ((WebViewUI) this.f174790d.f175795e.get()).f173806x0.U();
        return false;
    }
}
