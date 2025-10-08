package com.tencent.mm.plugin.scanner.ui;

import android.view.MenuItem;
import java.util.Map;

/* loaded from: classes3.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ConfirmScanBankCardResultUI f150210d;

    public g(ConfirmScanBankCardResultUI confirmScanBankCardResultUI) {
        this.f150210d = confirmScanBankCardResultUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Map map = ConfirmScanBankCardResultUI.f149940i;
        this.f150210d.K6();
        return true;
    }
}
