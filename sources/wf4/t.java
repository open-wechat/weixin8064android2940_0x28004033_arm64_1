package wf4;

import android.content.Intent;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerDayDetailUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class t implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLedgerDayDetailUI f391731a;

    public t(WalletLedgerDayDetailUI walletLedgerDayDetailUI) {
        this.f391731a = walletLedgerDayDetailUI;
    }

    @Override // wf4.a
    public void a(j itemData) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
    }

    @Override // wf4.a
    public void b(uf4.u itemData) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
        m2.j("MicroMsg.WalletLedgerDayDetailUI", "click item " + itemData.f372698a + ' ' + itemData.f372699b + ' ' + itemData.f372700c, null);
        int i16 = itemData.f372700c > 0 ? 10 : 11;
        WalletLedgerDayDetailUI walletLedgerDayDetailUI = this.f391731a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 5, Integer.valueOf(i16), Integer.valueOf(walletLedgerDayDetailUI.f170381f), Integer.valueOf(walletLedgerDayDetailUI.f170382g));
        Intent intent = new Intent();
        intent.putExtra("key_talker", walletLedgerDayDetailUI.f170380e);
        intent.putExtra("key_username", itemData.f372699b);
        intent.putExtra("key_amount", itemData.f372700c);
        intent.putExtra("key_date", itemData.f372698a);
        intent.putExtra("key_select_type", walletLedgerDayDetailUI.f170384i);
        oq4.l.j(walletLedgerDayDetailUI.getContext(), "wallet_core", ".ui.ledger.WalletLedgerPersonUI", intent, null);
    }

    @Override // wf4.a
    public void c(j itemData) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
    }
}
