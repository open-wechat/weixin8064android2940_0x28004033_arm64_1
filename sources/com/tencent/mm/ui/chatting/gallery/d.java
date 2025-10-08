package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandHistoryListUI f188852d;

    public d(AppBrandHistoryListUI appBrandHistoryListUI) {
        this.f188852d = appBrandHistoryListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f188852d.finish();
        return true;
    }
}
