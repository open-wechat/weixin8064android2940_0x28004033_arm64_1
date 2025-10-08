package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class k9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ n7 f175552d;

    public k9(n7 n7Var) {
        this.f175552d = n7Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        menuItem.getItemId();
        ((WebViewUI) this.f175552d.f175795e.get()).f173806x0.U();
        return false;
    }
}
