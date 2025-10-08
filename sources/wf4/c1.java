package wf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class c1 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerPersonDetailUI f391635d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(WalletLedgerPersonDetailUI walletLedgerPersonDetailUI) {
        super(false);
        this.f391635d = walletLedgerPersonDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        StringBuilder sb6 = new StringBuilder("click last month view:");
        WalletLedgerPersonDetailUI walletLedgerPersonDetailUI = this.f391635d;
        sb6.append(walletLedgerPersonDetailUI.f170419m);
        m2.j("MicroMsg.WalletLedgerPersonDetailUI", sb6.toString(), null);
        int i16 = walletLedgerPersonDetailUI.f170419m;
        walletLedgerPersonDetailUI.f170416g = (i16 * 100) + 1;
        walletLedgerPersonDetailUI.f170417h = (i16 * 100) + 31;
        walletLedgerPersonDetailUI.L6();
    }
}
