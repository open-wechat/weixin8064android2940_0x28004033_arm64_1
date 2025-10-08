package xg4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423583d;

    public m(FingerprintWalletLockUI fingerprintWalletLockUI) {
        this.f423583d = fingerprintWalletLockUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = FingerprintWalletLockUI.D;
        FingerprintWalletLockUI fingerprintWalletLockUI = this.f423583d;
        fingerprintWalletLockUI.O6();
        fingerprintWalletLockUI.P6(-1, 4, "need set finger print in system");
    }
}
