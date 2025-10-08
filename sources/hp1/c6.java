package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class c6 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ d6 f263886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(d6 d6Var) {
        super(false);
        this.f263886d = d6Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263886d.f263908i;
        WalletCollectQrCodeUI.T6(walletCollectQrCodeUI, walletCollectQrCodeUI.f91022i);
    }
}
