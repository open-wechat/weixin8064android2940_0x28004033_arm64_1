package bq2;

import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdDialog;

/* loaded from: classes14.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletFaceIdDialog f17395d;

    public q(WalletFaceIdDialog walletFaceIdDialog) {
        this.f17395d = walletFaceIdDialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17395d.f128791e.sendAccessibilityEvent(128);
    }
}
