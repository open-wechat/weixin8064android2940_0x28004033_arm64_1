package xg4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class n implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423584d;

    public n(FingerprintWalletLockUI fingerprintWalletLockUI) {
        this.f423584d = fingerprintWalletLockUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.FingerprintWalletLockUI", "cancel not support fingerprint dialog", null);
        int i16 = FingerprintWalletLockUI.D;
        FingerprintWalletLockUI fingerprintWalletLockUI = this.f423584d;
        fingerprintWalletLockUI.O6();
        fingerprintWalletLockUI.P6(0, 4, "user cancel reset wallet lock");
    }
}
