package wf4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class h1 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerPersonUI f391657d;

    public h1(WalletLedgerPersonUI walletLedgerPersonUI) {
        this.f391657d = walletLedgerPersonUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m2.s("MicroMsg.WalletLedgerPersonUI", "cancel loading", null);
        this.f391657d.finish();
    }
}
