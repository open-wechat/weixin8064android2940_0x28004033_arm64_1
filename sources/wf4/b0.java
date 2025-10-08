package wf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class b0 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerMainUI f391620d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(WalletLedgerMainUI walletLedgerMainUI) {
        super(false);
        this.f391620d = walletLedgerMainUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.WalletLedgerMainUI", "click fix header date", null);
        WalletLedgerMainUI walletLedgerMainUI = this.f391620d;
        u uVar = walletLedgerMainUI.E;
        if (uVar != null) {
            WalletLedgerMainUI.L6(walletLedgerMainUI, uVar.f391737d);
        } else {
            kotlin.jvm.internal.o.o("header");
            throw null;
        }
    }
}
