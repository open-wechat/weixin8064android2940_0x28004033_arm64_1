package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class u0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletIdCardCheckUI f169068d;

    public u0(WalletIdCardCheckUI walletIdCardCheckUI) {
        this.f169068d = walletIdCardCheckUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletIdCardCheckUI", "onbackbtn click", null);
        this.f169068d.finish();
        return false;
    }
}
