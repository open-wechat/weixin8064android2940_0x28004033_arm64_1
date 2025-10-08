package xg4;

import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;

/* loaded from: classes10.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423575d;

    public d(FingerprintWalletLockUI fingerprintWalletLockUI) {
        this.f423575d = fingerprintWalletLockUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f423575d.f171256e.setVisibility(0);
    }
}
