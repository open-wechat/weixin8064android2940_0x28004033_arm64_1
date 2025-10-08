package wf4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class w implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerMainUI f391757d;

    public w(WalletLedgerMainUI walletLedgerMainUI) {
        this.f391757d = walletLedgerMainUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m2.s("MicroMsg.WalletLedgerMainUI", "cancel loading", null);
        this.f391757d.finish();
    }
}
