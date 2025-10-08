package xg4;

import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;

/* loaded from: classes10.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423577d;

    public f(FingerprintWalletLockUI fingerprintWalletLockUI) {
        this.f423577d = fingerprintWalletLockUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        wg4.a.b();
        wg4.a.a(this.f423577d.f171268t);
        wg4.a.f391910a = -1L;
        com.tencent.mm.plugin.walletlock.model.l.instance.l(true);
    }
}
