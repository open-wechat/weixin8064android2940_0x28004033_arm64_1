package wf4;

import android.widget.TextView;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonDetailUI;

/* loaded from: classes10.dex */
public final class d1 implements t1 {

    /* renamed from: a */
    public final /* synthetic */ WalletLedgerPersonDetailUI f391639a;

    public d1(WalletLedgerPersonDetailUI walletLedgerPersonDetailUI) {
        this.f391639a = walletLedgerPersonDetailUI;
    }

    @Override // wf4.t1
    public void a(int i16) {
        int i17 = i16 != 0 ? i16 != 101 ? i16 != 201 ? i16 != 301 ? -1 : 5 : 4 : 6 : 3;
        WalletLedgerPersonDetailUI walletLedgerPersonDetailUI = this.f391639a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 4, Integer.valueOf(i17), Integer.valueOf(walletLedgerPersonDetailUI.f170416g), Integer.valueOf(walletLedgerPersonDetailUI.f170417h));
        u1 u1Var = walletLedgerPersonDetailUI.f170422p;
        if (u1Var != null) {
            u1Var.z();
        }
        walletLedgerPersonDetailUI.f170420n = i16;
        TextView textView = walletLedgerPersonDetailUI.f170427u;
        if (textView == null) {
            kotlin.jvm.internal.o.o("typeText");
            throw null;
        }
        textView.setText(walletLedgerPersonDetailUI.getContext().getString(uf4.p.f372672f.c(walletLedgerPersonDetailUI.f170420n)));
        walletLedgerPersonDetailUI.L6();
    }
}
