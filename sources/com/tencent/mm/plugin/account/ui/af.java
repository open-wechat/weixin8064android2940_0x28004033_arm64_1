package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class af implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileSendSmsUI f69415d;

    public af(RegByMobileSendSmsUI regByMobileSendSmsUI) {
        this.f69415d = regByMobileSendSmsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = RegByMobileSendSmsUI.A;
        RegByMobileSendSmsUI regByMobileSendSmsUI = this.f69415d;
        tw4.e1.t(regByMobileSendSmsUI, regByMobileSendSmsUI.getString(R.string.hwm), "", new xe(regByMobileSendSmsUI), null);
        return true;
    }
}
