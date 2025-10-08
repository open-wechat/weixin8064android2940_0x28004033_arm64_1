package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class k3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectSexUI f151727d;

    public k3(SelectSexUI selectSexUI) {
        this.f151727d = selectSexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectSexUI selectSexUI = this.f151727d;
        selectSexUI.hideVKB();
        selectSexUI.finish();
        return true;
    }
}
