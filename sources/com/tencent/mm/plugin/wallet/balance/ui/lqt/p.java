package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public final class p implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletKnowLqtFullScreenVideoUI f168292d;

    public p(WalletKnowLqtFullScreenVideoUI walletKnowLqtFullScreenVideoUI) {
        this.f168292d = walletKnowLqtFullScreenVideoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f168292d.finish();
        return true;
    }
}
