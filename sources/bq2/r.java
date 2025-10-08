package bq2;

import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdDialog;

/* loaded from: classes14.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletFaceIdDialog f17396d;

    public r(WalletFaceIdDialog walletFaceIdDialog) {
        this.f17396d = walletFaceIdDialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17396d.f128791e.sendAccessibilityEvent(128);
    }
}
