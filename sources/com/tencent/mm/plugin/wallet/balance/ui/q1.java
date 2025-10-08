package com.tencent.mm.plugin.wallet.balance.ui;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.ui.widget.dialog.l3;
import java.util.List;

/* loaded from: classes10.dex */
public class q1 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f168478a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f168479b;

    public q1(WalletBalanceSaveUI walletBalanceSaveUI, List list) {
        this.f168479b = walletBalanceSaveUI;
        this.f168478a = list;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() throws Throwable {
        WalletBalanceSaveUI walletBalanceSaveUI = this.f168479b;
        ye4.d dVar = walletBalanceSaveUI.f167816u;
        if (dVar != null) {
            dVar.c();
            int i16 = walletBalanceSaveUI.f167816u.f435252m;
            if (i16 < 0 || i16 >= this.f168478a.size()) {
                walletBalanceSaveUI.f167805g = null;
                walletBalanceSaveUI.Q6();
            } else {
                walletBalanceSaveUI.f167805g = (Bankcard) walletBalanceSaveUI.f167804f.get(walletBalanceSaveUI.f167816u.f435252m);
                walletBalanceSaveUI.Q6();
            }
        }
    }
}
