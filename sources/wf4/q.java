package wf4;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerDayDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class q extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLedgerDayDetailUI f391712d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(WalletLedgerDayDetailUI walletLedgerDayDetailUI) {
        super(false);
        this.f391712d = walletLedgerDayDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.WalletLedgerDayDetailUI", "clickTypeBtnListener", null);
        WalletLedgerDayDetailUI walletLedgerDayDetailUI = this.f391712d;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 5, 2, Integer.valueOf(walletLedgerDayDetailUI.f170381f), Integer.valueOf(walletLedgerDayDetailUI.f170382g));
        AppCompatActivity context = walletLedgerDayDetailUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        u1 u1Var = new u1(context);
        walletLedgerDayDetailUI.f170385m = u1Var;
        u1Var.B(walletLedgerDayDetailUI.f170384i);
        u1 u1Var2 = walletLedgerDayDetailUI.f170385m;
        kotlin.jvm.internal.o.d(u1Var2);
        s callback = walletLedgerDayDetailUI.f170394v;
        kotlin.jvm.internal.o.g(callback, "callback");
        u1Var2.R = callback;
        u1 u1Var3 = walletLedgerDayDetailUI.f170385m;
        kotlin.jvm.internal.o.d(u1Var3);
        u1Var3.A();
    }
}
