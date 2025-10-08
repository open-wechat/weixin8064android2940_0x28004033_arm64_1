package com.tencent.mm.plugin.wallet_ecard.ui;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletECardFinishUI f171011d;

    public j(WalletECardFinishUI walletECardFinishUI) {
        this.f171011d = walletECardFinishUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        m2.j("MicroMsg.WalletECardFinishUI", "press back btn", null);
        this.f171011d.f170988e.performClick();
        return false;
    }
}
