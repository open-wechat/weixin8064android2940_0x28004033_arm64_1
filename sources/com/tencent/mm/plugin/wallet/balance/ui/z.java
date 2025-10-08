package com.tencent.mm.plugin.wallet.balance.ui;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;
import java.util.List;

/* loaded from: classes10.dex */
public class z implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f168517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f168518b;

    public z(WalletBalanceFetchUI walletBalanceFetchUI, List list) {
        this.f168518b = walletBalanceFetchUI;
        this.f168517a = list;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() throws Throwable {
        int i16;
        WalletBalanceFetchUI walletBalanceFetchUI = this.f168518b;
        List list = this.f168517a;
        if (list == null || (i16 = walletBalanceFetchUI.Q.f435252m) < 0 || i16 >= list.size()) {
            m2.j("MicroMsg.WalletBalanceFetchUI", "add new card", null);
            int i17 = WalletBalanceFetchUI.X;
            walletBalanceFetchUI.U6();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[4];
            objArr[0] = walletBalanceFetchUI.M;
            objArr[1] = 9;
            Bankcard bankcard = walletBalanceFetchUI.f167757f;
            objArr[2] = bankcard != null ? bankcard.field_bankcardType : "";
            objArr[3] = bankcard != null ? bankcard.field_bindSerial : "";
            g0Var.c(16398, objArr);
        } else {
            walletBalanceFetchUI.f167757f = (Bankcard) list.get(walletBalanceFetchUI.Q.f435252m);
            walletBalanceFetchUI.Y6();
            m2.j("MicroMsg.WalletBalanceFetchUI", "bankcard: %s", walletBalanceFetchUI.f167757f.field_desc);
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[4];
            objArr2[0] = walletBalanceFetchUI.M;
            objArr2[1] = 2;
            Bankcard bankcard2 = walletBalanceFetchUI.f167757f;
            objArr2[2] = bankcard2 != null ? bankcard2.field_bankcardType : "";
            objArr2[3] = bankcard2 != null ? bankcard2.field_bindSerial : "";
            g0Var2.c(16398, objArr2);
        }
        int i18 = WalletBalanceFetchUI.X;
        walletBalanceFetchUI.Z6();
        walletBalanceFetchUI.getClass();
        walletBalanceFetchUI.Q.c();
    }
}
