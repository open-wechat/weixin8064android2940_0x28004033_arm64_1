package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class z2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginByMobileSendSmsUI f69988d;

    public z2(LoginByMobileSendSmsUI loginByMobileSendSmsUI) {
        this.f69988d = loginByMobileSendSmsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = LoginByMobileSendSmsUI.E;
        LoginByMobileSendSmsUI loginByMobileSendSmsUI = this.f69988d;
        tw4.e1.t(loginByMobileSendSmsUI, loginByMobileSendSmsUI.getString(R.string.hwm), "", new y2(loginByMobileSendSmsUI), null);
        return true;
    }
}
