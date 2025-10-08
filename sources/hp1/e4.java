package hp1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes3.dex */
public class e4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f263914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263915e;

    public e4(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16) {
        this.f263915e = walletCollectQrCodeUI;
        this.f263914d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263915e;
        co.a.makeText(walletCollectQrCodeUI.getContext(), walletCollectQrCodeUI.getString(R.string.b_v), 1).show();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 17, Integer.valueOf(this.f263914d));
    }
}
