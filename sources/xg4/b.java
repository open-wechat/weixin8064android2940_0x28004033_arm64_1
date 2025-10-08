package xg4;

import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423573d;

    public b(FingerprintWalletLockUI fingerprintWalletLockUI) {
        this.f423573d = fingerprintWalletLockUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f423573d.finish();
    }
}
