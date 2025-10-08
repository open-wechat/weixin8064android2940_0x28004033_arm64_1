package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class f4 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ String f263922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(WalletCollectQrCodeUI walletCollectQrCodeUI, String str) {
        super(false);
        this.f263922d = str;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        String str = this.f263922d;
        if (x8.K0(str)) {
            return;
        }
        com.tencent.mm.wallet_core.ui.r1.Y(com.tencent.mm.sdk.platformtools.a3.f181960a, str, true);
    }
}
