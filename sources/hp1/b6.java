package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class b6 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ d6 f263875d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(d6 d6Var) {
        super(false);
        this.f263875d = d6Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        com.tencent.mm.plugin.newtips.model.p pVarGa = jc3.i.ga();
        d6 d6Var = this.f263875d;
        pVarGa.a(d6Var.f263906g);
        WalletCollectQrCodeUI walletCollectQrCodeUI = d6Var.f263908i;
        if (walletCollectQrCodeUI.f91018e == 2) {
            WalletCollectQrCodeUI.S6(walletCollectQrCodeUI, 1);
        } else {
            WalletCollectQrCodeUI.S6(walletCollectQrCodeUI, 2);
        }
    }
}
