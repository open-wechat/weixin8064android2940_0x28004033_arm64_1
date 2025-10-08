package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.c60;

/* loaded from: classes10.dex */
public class h5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f263946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c60 f263947e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j11.z0 f263948f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263949g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16, c60 c60Var, j11.z0 z0Var) {
        super(false);
        this.f263949g = walletCollectQrCodeUI;
        this.f263946d = i16;
        this.f263947e = c60Var;
        this.f263948f = z0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 21, Integer.valueOf(this.f263946d));
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263949g;
        walletCollectQrCodeUI.S = 3;
        walletCollectQrCodeUI.L6(this.f263947e.f396187e, this.f263948f);
    }
}
