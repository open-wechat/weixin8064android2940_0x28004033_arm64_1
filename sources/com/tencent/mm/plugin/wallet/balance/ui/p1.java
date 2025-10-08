package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.List;
import tw4.t4;

/* loaded from: classes10.dex */
public class p1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f168474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f168475e;

    public p1(WalletBalanceSaveUI walletBalanceSaveUI, List list) {
        this.f168475e = walletBalanceSaveUI;
        this.f168474d = list;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        WalletBalanceSaveUI walletBalanceSaveUI = this.f168475e;
        ye4.d dVar = walletBalanceSaveUI.f167816u;
        if (dVar != null) {
            dVar.c();
            if (i16 < this.f168474d.size()) {
                walletBalanceSaveUI.f167805g = (Bankcard) walletBalanceSaveUI.f167804f.get(i16);
                walletBalanceSaveUI.Q6();
            } else {
                walletBalanceSaveUI.f167805g = null;
                walletBalanceSaveUI.Q6();
            }
        }
    }
}
