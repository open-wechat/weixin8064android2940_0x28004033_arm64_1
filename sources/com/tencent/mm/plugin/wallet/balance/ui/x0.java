package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class x0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceManagerUI f168510d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(WalletBalanceManagerUI walletBalanceManagerUI) {
        super(false);
        this.f168510d = walletBalanceManagerUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ArrayList arrayListJ = me4.f1.aa().da().j();
        WalletBalanceManagerUI walletBalanceManagerUI = this.f168510d;
        if (arrayListJ == null || arrayListJ.size() == 0) {
            m2.j("MicroMsg.WalletBalanceManagerUI", "mBankcardList is empty, do bind card to fetch", null);
            int i16 = WalletBalanceManagerUI.B;
            tw4.e1.J(walletBalanceManagerUI, false, walletBalanceManagerUI.getString(R.string.f49230kf0), "", walletBalanceManagerUI.getString(R.string.kez), walletBalanceManagerUI.getString(R.string.f46319sg), new q0(walletBalanceManagerUI), new r0(walletBalanceManagerUI));
        } else {
            m2.j("MicroMsg.WalletBalanceManagerUI", "mBankcardList is valid, to do fetch", null);
            com.tencent.mm.wallet_core.a.j(walletBalanceManagerUI, he4.h.class, null, null);
            com.tencent.mm.wallet_core.ui.r1.s0(15, 1);
        }
    }
}
