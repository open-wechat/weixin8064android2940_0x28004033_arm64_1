package wf4;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class x extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerMainUI f391762d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(WalletLedgerMainUI walletLedgerMainUI) {
        super(false);
        this.f391762d = walletLedgerMainUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.WalletLedgerMainUI", "clickTypeBtnListener", null);
        WalletLedgerMainUI walletLedgerMainUI = this.f391762d;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 1, 2, Integer.valueOf(walletLedgerMainUI.f170396f), Integer.valueOf(walletLedgerMainUI.f170397g));
        u1 u1Var = walletLedgerMainUI.f170406s;
        if (u1Var != null) {
            u1Var.z();
            walletLedgerMainUI.f170406s = null;
        }
        AppCompatActivity context = walletLedgerMainUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        u1 u1Var2 = new u1(context);
        walletLedgerMainUI.f170406s = u1Var2;
        u1Var2.B(walletLedgerMainUI.f170404q);
        u1 u1Var3 = walletLedgerMainUI.f170406s;
        kotlin.jvm.internal.o.d(u1Var3);
        h0 callback = walletLedgerMainUI.G;
        kotlin.jvm.internal.o.g(callback, "callback");
        u1Var3.R = callback;
        u1 u1Var4 = walletLedgerMainUI.f170406s;
        kotlin.jvm.internal.o.d(u1Var4);
        u1Var4.A();
    }
}
