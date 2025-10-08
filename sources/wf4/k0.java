package wf4;

import android.content.Intent;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class k0 implements a {

    /* renamed from: a */
    public final /* synthetic */ WalletLedgerMainUI f391679a;

    public k0(WalletLedgerMainUI walletLedgerMainUI) {
        this.f391679a = walletLedgerMainUI;
    }

    @Override // wf4.a
    public void a(j itemData) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
        m2.j("MicroMsg.WalletLedgerMainUI", "click header ", null);
        WalletLedgerMainUI.L6(this.f391679a, itemData.f391668b.f391673b);
    }

    @Override // wf4.a
    public void b(uf4.u itemData) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
        m2.j("MicroMsg.WalletLedgerMainUI", "click item " + itemData.f372698a + ' ' + itemData.f372699b + ' ' + itemData.f372700c, null);
        int i16 = itemData.f372700c > 0 ? 10 : 11;
        WalletLedgerMainUI walletLedgerMainUI = this.f391679a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 1, Integer.valueOf(i16), Integer.valueOf(walletLedgerMainUI.f170396f), Integer.valueOf(walletLedgerMainUI.f170397g));
        Intent intent = new Intent();
        intent.putExtra("key_talker", walletLedgerMainUI.f170395e);
        intent.putExtra("key_username", itemData.f372699b);
        intent.putExtra("key_amount", itemData.f372700c);
        int i17 = walletLedgerMainUI.f170405r;
        if (i17 == 3) {
            if (walletLedgerMainUI.f170403p == 2) {
                u uVar = walletLedgerMainUI.E;
                if (uVar == null) {
                    kotlin.jvm.internal.o.o("header");
                    throw null;
                }
                intent.putExtra("key_from_date", uVar.f391737d);
                u uVar2 = walletLedgerMainUI.E;
                if (uVar2 == null) {
                    kotlin.jvm.internal.o.o("header");
                    throw null;
                }
                intent.putExtra("key_to_date", uVar2.f391738e);
            } else {
                intent.putExtra("key_date", itemData.f372698a);
            }
        } else if (i17 != 2 && walletLedgerMainUI.f170403p == 2) {
            intent.putExtra("key_from_date", ((itemData.f372698a / 100) * 100) + 1);
            intent.putExtra("key_to_date", ((itemData.f372698a / 100) * 100) + 32);
        } else {
            intent.putExtra("key_date", itemData.f372698a);
        }
        intent.putExtra("key_select_type", walletLedgerMainUI.f170404q);
        oq4.l.j(walletLedgerMainUI.getContext(), "wallet_core", ".ui.ledger.WalletLedgerPersonUI", intent, null);
    }

    @Override // wf4.a
    public void c(j itemData) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
        StringBuilder sb6 = new StringBuilder("click detail ");
        k kVar = itemData.f391668b;
        sb6.append(kVar.f391673b);
        sb6.append(' ');
        sb6.append(kVar.f391674c);
        m2.j("MicroMsg.WalletLedgerMainUI", sb6.toString(), null);
        WalletLedgerMainUI walletLedgerMainUI = this.f391679a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 1, 15, Integer.valueOf(walletLedgerMainUI.f170396f), Integer.valueOf(walletLedgerMainUI.f170397g));
        Intent intent = new Intent();
        intent.putExtra("key_talker", walletLedgerMainUI.f170395e);
        int i16 = walletLedgerMainUI.f170405r;
        if (i16 == 3) {
            u uVar = walletLedgerMainUI.E;
            if (uVar == null) {
                kotlin.jvm.internal.o.o("header");
                throw null;
            }
            intent.putExtra("key_from_date", uVar.f391737d);
            u uVar2 = walletLedgerMainUI.E;
            if (uVar2 == null) {
                kotlin.jvm.internal.o.o("header");
                throw null;
            }
            intent.putExtra("key_to_date", uVar2.f391738e);
        } else if (i16 != 2) {
            intent.putExtra("key_from_date", ((kVar.f391673b / 100) * 100) + 1);
            intent.putExtra("key_to_date", ((kVar.f391673b / 100) * 100) + 32);
        }
        intent.putExtra("key_select_type", walletLedgerMainUI.f170404q);
        oq4.l.j(walletLedgerMainUI.getContext(), "wallet_core", ".ui.ledger.WalletLedgerDayDetailUI", intent, null);
    }
}
