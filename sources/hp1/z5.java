package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.wb4;

/* loaded from: classes10.dex */
public class z5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a6 f264151d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(a6 a6Var) {
        super(false);
        this.f264151d = a6Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(40);
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264151d.f263866f;
        wb4 wb4Var = walletCollectQrCodeUI.f91020g.W.f409704d;
        String str = wb4Var.f413272d;
        String str2 = wb4Var.f413273e;
        walletCollectQrCodeUI.getClass();
        com.tencent.mm.wallet_core.ui.r1.e0(str, str2, 0, 1072, new t5(walletCollectQrCodeUI, 2, 2));
    }
}
