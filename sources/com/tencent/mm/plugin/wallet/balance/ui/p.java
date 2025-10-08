package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import tw4.t4;

/* loaded from: classes10.dex */
public class p implements t4 {

    /* renamed from: d */
    public final /* synthetic */ List f168471d;

    /* renamed from: e */
    public final /* synthetic */ c0 f168472e;

    public p(c0 c0Var, List list) {
        this.f168472e = c0Var;
        this.f168471d = list;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        c0 c0Var = this.f168472e;
        List list = this.f168471d;
        if (list == null || i16 >= list.size()) {
            m2.j("MicroMsg.WalletBalanceFetchUI", "add new card", null);
            WalletBalanceFetchUI walletBalanceFetchUI = c0Var.f167842d;
            int i17 = WalletBalanceFetchUI.X;
            walletBalanceFetchUI.U6();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[4];
            objArr[0] = c0Var.f167842d.M;
            objArr[1] = 9;
            Bankcard bankcard = c0Var.f167842d.f167757f;
            objArr[2] = bankcard != null ? bankcard.field_bankcardType : "";
            objArr[3] = bankcard != null ? bankcard.field_bindSerial : "";
            g0Var.c(16398, objArr);
        } else {
            c0Var.f167842d.f167757f = (Bankcard) list.get(i16);
            c0Var.f167842d.Y6();
            m2.j("MicroMsg.WalletBalanceFetchUI", "bankcard: %s", c0Var.f167842d.f167757f.field_desc);
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[4];
            objArr2[0] = c0Var.f167842d.M;
            objArr2[1] = 2;
            Bankcard bankcard2 = c0Var.f167842d.f167757f;
            objArr2[2] = bankcard2 != null ? bankcard2.field_bankcardType : "";
            objArr2[3] = bankcard2 != null ? bankcard2.field_bindSerial : "";
            g0Var2.c(16398, objArr2);
        }
        WalletBalanceFetchUI walletBalanceFetchUI2 = c0Var.f167842d;
        int i18 = WalletBalanceFetchUI.X;
        walletBalanceFetchUI2.Z6();
        c0Var.f167842d.getClass();
    }
}
