package wf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes7.dex */
public final class m1 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLedgerPersonUI f391690d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(WalletLedgerPersonUI walletLedgerPersonUI) {
        super(false);
        this.f391690d = walletLedgerPersonUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        StringBuilder sb6 = new StringBuilder("click footer all trade view ");
        WalletLedgerPersonUI walletLedgerPersonUI = this.f391690d;
        sb6.append(walletLedgerPersonUI.f170434f);
        m2.j("MicroMsg.WalletLedgerPersonUI", sb6.toString(), null);
        walletLedgerPersonUI.L6();
    }
}
