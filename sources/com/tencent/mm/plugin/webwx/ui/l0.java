package com.tencent.mm.plugin.webwx.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class l0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebWXUnlockUI f177851d;

    public l0(WebWXUnlockUI webWXUnlockUI) {
        this.f177851d = webWXUnlockUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f177851d.finish();
        return true;
    }
}
