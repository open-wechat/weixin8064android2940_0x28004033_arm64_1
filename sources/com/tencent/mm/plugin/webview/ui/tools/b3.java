package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class b3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthWechatUI f173886d;

    public b3(SDKOAuthWechatUI sDKOAuthWechatUI) {
        this.f173886d = sDKOAuthWechatUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f173886d.finish();
        return true;
    }
}
