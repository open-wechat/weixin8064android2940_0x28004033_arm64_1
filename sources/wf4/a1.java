package wf4;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class a1 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerPersonDetailUI f391616d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(WalletLedgerPersonDetailUI walletLedgerPersonDetailUI) {
        super(false);
        this.f391616d = walletLedgerPersonDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.WalletLedgerPersonDetailUI", "clickTypeBtnListener", null);
        WalletLedgerPersonDetailUI walletLedgerPersonDetailUI = this.f391616d;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 4, 2, Integer.valueOf(walletLedgerPersonDetailUI.f170416g), Integer.valueOf(walletLedgerPersonDetailUI.f170417h));
        u1 u1Var = walletLedgerPersonDetailUI.f170422p;
        if (u1Var != null) {
            u1Var.z();
            walletLedgerPersonDetailUI.f170422p = null;
        }
        AppCompatActivity context = walletLedgerPersonDetailUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        u1 u1Var2 = new u1(context);
        walletLedgerPersonDetailUI.f170422p = u1Var2;
        u1Var2.B(walletLedgerPersonDetailUI.f170420n);
        u1 u1Var3 = walletLedgerPersonDetailUI.f170422p;
        kotlin.jvm.internal.o.d(u1Var3);
        d1 callback = walletLedgerPersonDetailUI.C;
        kotlin.jvm.internal.o.g(callback, "callback");
        u1Var3.R = callback;
        u1 u1Var4 = walletLedgerPersonDetailUI.f170422p;
        kotlin.jvm.internal.o.d(u1Var4);
        u1Var4.A();
    }
}
