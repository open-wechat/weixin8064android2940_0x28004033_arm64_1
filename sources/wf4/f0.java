package wf4;

import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;

/* loaded from: classes10.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLedgerMainUI f391647d;

    public f0(WalletLedgerMainUI walletLedgerMainUI) {
        this.f391647d = walletLedgerMainUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f391647d.f170401n = false;
    }
}
