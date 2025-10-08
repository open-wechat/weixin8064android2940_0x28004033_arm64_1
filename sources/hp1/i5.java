package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.c60;

/* loaded from: classes10.dex */
public class i5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c60 f263964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j11.z0 f263965e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263966f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(WalletCollectQrCodeUI walletCollectQrCodeUI, c60 c60Var, j11.z0 z0Var) {
        super(false);
        this.f263966f = walletCollectQrCodeUI;
        this.f263964d = c60Var;
        this.f263965e = z0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263966f;
        walletCollectQrCodeUI.S = 3;
        walletCollectQrCodeUI.L6(this.f263964d.f396188f, this.f263965e);
    }
}
