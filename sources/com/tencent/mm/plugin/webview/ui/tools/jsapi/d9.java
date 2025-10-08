package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class d9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShareToQQWeiboUI f174954d;

    public d9(ShareToQQWeiboUI shareToQQWeiboUI) {
        this.f174954d = shareToQQWeiboUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShareToQQWeiboUI shareToQQWeiboUI = this.f174954d;
        shareToQQWeiboUI.hideVKB();
        shareToQQWeiboUI.finish();
        return true;
    }
}
