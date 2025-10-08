package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class r0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148610d;

    public r0(RemittanceBaseUI remittanceBaseUI) {
        this.f148610d = remittanceBaseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws ClassNotFoundException {
        RemittanceBaseUI remittanceBaseUI = this.f148610d;
        int i16 = remittanceBaseUI.f147820n;
        if (i16 == 1 || i16 == 6) {
            remittanceBaseUI.P6();
            remittanceBaseUI.finish();
        } else if (i16 == 2 || i16 == 5) {
            remittanceBaseUI.finish();
        } else {
            remittanceBaseUI.U6();
        }
        remittanceBaseUI.N6();
        return true;
    }
}
