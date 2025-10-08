package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import tw4.t4;

/* loaded from: classes10.dex */
public class e0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f167854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167855e;

    public e0(WalletBalanceFetchUI walletBalanceFetchUI, List list) {
        this.f167855e = walletBalanceFetchUI;
        this.f167854d = list;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        WalletBalanceFetchUI walletBalanceFetchUI = this.f167855e;
        List list = this.f167854d;
        if (list == null || i16 >= list.size()) {
            m2.j("MicroMsg.WalletBalanceFetchUI", "showRecommendBanks, select card in error index " + i16, null);
        } else {
            walletBalanceFetchUI.f167757f = (Bankcard) list.get(i16);
            walletBalanceFetchUI.Y6();
            m2.j("MicroMsg.WalletBalanceFetchUI", "showRecommendBanks, bankcard: %s", walletBalanceFetchUI.f167757f.field_desc);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[4];
            objArr[0] = walletBalanceFetchUI.M;
            objArr[1] = 2;
            Bankcard bankcard = walletBalanceFetchUI.f167757f;
            objArr[2] = bankcard != null ? bankcard.field_bankcardType : "";
            objArr[3] = bankcard != null ? bankcard.field_bindSerial : "";
            g0Var.c(16398, objArr);
        }
        int i17 = WalletBalanceFetchUI.X;
        walletBalanceFetchUI.Z6();
        walletBalanceFetchUI.getClass();
    }
}
