package xg4;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class e implements wg4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423576a;

    public e(FingerprintWalletLockUI fingerprintWalletLockUI) {
        this.f423576a = fingerprintWalletLockUI;
    }

    @Override // wg4.g
    public void e(int i16, String str) {
        m2.j("MicroMsg.FingerprintWalletLockUI", "open fingerprint lock onFinish errCode: %d, errMsg: %s", Integer.valueOf(i16), str);
        FingerprintWalletLockUI fingerprintWalletLockUI = this.f423576a;
        if (i16 != 0) {
            String string = fingerprintWalletLockUI.getString(R.string.knr);
            int i17 = FingerprintWalletLockUI.D;
            fingerprintWalletLockUI.T6(string);
            return;
        }
        int i18 = FingerprintWalletLockUI.D;
        fingerprintWalletLockUI.M6();
        x3.h(new f(fingerprintWalletLockUI));
        co.a.makeText(fingerprintWalletLockUI, R.string.kns, 0).show();
        ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().k(2);
        com.tencent.mm.plugin.walletlock.model.n.INSTANCE.i();
        fingerprintWalletLockUI.P6(-1, 0, "open fingerprint lock ok");
    }
}
