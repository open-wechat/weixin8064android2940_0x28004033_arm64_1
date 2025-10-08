package wf4;

import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;

/* loaded from: classes10.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLedgerMainUI f391638d;

    public d0(WalletLedgerMainUI walletLedgerMainUI) {
        this.f391638d = walletLedgerMainUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f391638d.f170401n = false;
    }
}
