package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class y3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelfQRCodeUI f152213d;

    public y3(SelfQRCodeUI selfQRCodeUI) {
        this.f152213d = selfQRCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelfQRCodeUI selfQRCodeUI = this.f152213d;
        selfQRCodeUI.hideVKB();
        selfQRCodeUI.finish();
        return true;
    }
}
