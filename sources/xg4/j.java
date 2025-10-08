package xg4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j implements wg4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423581a;

    public j(FingerprintWalletLockUI fingerprintWalletLockUI) {
        this.f423581a = fingerprintWalletLockUI;
    }

    @Override // wg4.g
    public void e(int i16, String str) {
        m2.j("MicroMsg.FingerprintWalletLockUI", "prepare onFinish errCode: %d, errMsg: %s, time: %d", Integer.valueOf(i16), str, Long.valueOf(System.currentTimeMillis()));
        FingerprintWalletLockUI fingerprintWalletLockUI = this.f423581a;
        if (fingerprintWalletLockUI.f171274z) {
            m2.j("MicroMsg.FingerprintWalletLockUI", "has cancelled and return", null);
        } else if (i16 == 0) {
            fingerprintWalletLockUI.R6();
        } else {
            fingerprintWalletLockUI.T6(fingerprintWalletLockUI.getString(R.string.knq));
        }
    }
}
