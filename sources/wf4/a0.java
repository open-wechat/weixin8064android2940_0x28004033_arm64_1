package wf4;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class a0 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerMainUI f391615d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(WalletLedgerMainUI walletLedgerMainUI) {
        super(false);
        this.f391615d = walletLedgerMainUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletLedgerMainUI walletLedgerMainUI = this.f391615d;
        int i16 = walletLedgerMainUI.f170403p;
        if (i16 == 1) {
            walletLedgerMainUI.f170403p = 2;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 1, 13, Integer.valueOf(walletLedgerMainUI.f170396f), Integer.valueOf(walletLedgerMainUI.f170397g));
        } else if (i16 == 2) {
            walletLedgerMainUI.f170403p = 1;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 1, 14, Integer.valueOf(walletLedgerMainUI.f170396f), Integer.valueOf(walletLedgerMainUI.f170397g));
        }
        walletLedgerMainUI.P6(walletLedgerMainUI.f170403p);
        StringBuilder sb6 = new StringBuilder("click switch MODE_DAY:");
        sb6.append(walletLedgerMainUI.f170403p == 1);
        sb6.append(" visible:");
        LinearLayout linearLayout = walletLedgerMainUI.f170413z;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("noTradeLayout");
            throw null;
        }
        sb6.append(linearLayout.getVisibility() != 0);
        m2.j("MicroMsg.WalletLedgerMainUI", sb6.toString(), null);
        LinearLayout linearLayout2 = walletLedgerMainUI.f170413z;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("noTradeLayout");
            throw null;
        }
        if (linearLayout2.getVisibility() != 0) {
            walletLedgerMainUI.O6(0);
        }
    }
}
