package wf4;

import android.widget.TextView;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;

/* loaded from: classes10.dex */
public final class h0 implements t1 {

    /* renamed from: a */
    public final /* synthetic */ WalletLedgerMainUI f391656a;

    public h0(WalletLedgerMainUI walletLedgerMainUI) {
        this.f391656a = walletLedgerMainUI;
    }

    @Override // wf4.t1
    public void a(int i16) {
        int i17 = i16 != 0 ? i16 != 101 ? i16 != 201 ? i16 != 301 ? -1 : 5 : 4 : 6 : 3;
        WalletLedgerMainUI walletLedgerMainUI = this.f391656a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 1, Integer.valueOf(i17), Integer.valueOf(walletLedgerMainUI.f170396f), Integer.valueOf(walletLedgerMainUI.f170397g));
        u1 u1Var = walletLedgerMainUI.f170406s;
        if (u1Var != null) {
            u1Var.z();
        }
        walletLedgerMainUI.f170404q = i16;
        TextView textView = walletLedgerMainUI.f170412y;
        if (textView == null) {
            kotlin.jvm.internal.o.o("typeText");
            throw null;
        }
        textView.setText(walletLedgerMainUI.getContext().getString(uf4.p.f372672f.c(walletLedgerMainUI.f170404q)));
        walletLedgerMainUI.O6(0);
    }
}
