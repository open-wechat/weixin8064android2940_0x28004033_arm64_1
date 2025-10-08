package wf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class z extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerMainUI f391779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(WalletLedgerMainUI walletLedgerMainUI) {
        super(false);
        this.f391779d = walletLedgerMainUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        StringBuilder sb6 = new StringBuilder("click last month view:");
        WalletLedgerMainUI walletLedgerMainUI = this.f391779d;
        sb6.append(walletLedgerMainUI.f170400m);
        m2.j("MicroMsg.WalletLedgerMainUI", sb6.toString(), null);
        walletLedgerMainUI.O6(walletLedgerMainUI.f170400m);
    }
}
