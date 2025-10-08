package xg4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class k implements DialogInterface.OnClickListener {
    public k(FingerprintWalletLockUI fingerprintWalletLockUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.FingerprintWalletLockUI", "click negative button", null);
    }
}
