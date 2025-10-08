package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public final class f2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70174d;

    public f2(WalletAddAddressUI walletAddAddressUI) {
        this.f70174d = walletAddAddressUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        int i16 = WalletAddAddressUI.G;
        this.f70174d.M6();
        return false;
    }
}
