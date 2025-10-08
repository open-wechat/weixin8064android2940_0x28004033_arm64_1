package wf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes7.dex */
public final class l1 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerPersonUI f391681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(WalletLedgerPersonUI walletLedgerPersonUI) {
        super(false);
        this.f391681d = walletLedgerPersonUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        StringBuilder sb6 = new StringBuilder("click all trade view ");
        WalletLedgerPersonUI walletLedgerPersonUI = this.f391681d;
        sb6.append(walletLedgerPersonUI.f170434f);
        m2.j("MicroMsg.WalletLedgerPersonUI", sb6.toString(), null);
        walletLedgerPersonUI.L6();
    }
}
