package wf4;

import android.widget.TextView;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerDayDetailUI;

/* loaded from: classes10.dex */
public final class s implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLedgerDayDetailUI f391729a;

    public s(WalletLedgerDayDetailUI walletLedgerDayDetailUI) {
        this.f391729a = walletLedgerDayDetailUI;
    }

    @Override // wf4.t1
    public void a(int i16) {
        int i17 = i16 != 0 ? i16 != 101 ? i16 != 201 ? i16 != 301 ? -1 : 5 : 4 : 6 : 3;
        WalletLedgerDayDetailUI walletLedgerDayDetailUI = this.f391729a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 5, Integer.valueOf(i17), Integer.valueOf(walletLedgerDayDetailUI.f170381f), Integer.valueOf(walletLedgerDayDetailUI.f170382g));
        u1 u1Var = walletLedgerDayDetailUI.f170385m;
        if (u1Var != null) {
            u1Var.z();
        }
        walletLedgerDayDetailUI.f170384i = i16;
        TextView textView = walletLedgerDayDetailUI.f170389q;
        if (textView == null) {
            kotlin.jvm.internal.o.o("typeText");
            throw null;
        }
        textView.setText(walletLedgerDayDetailUI.getContext().getString(uf4.p.f372672f.c(walletLedgerDayDetailUI.f170384i)));
        walletLedgerDayDetailUI.M6();
    }
}
