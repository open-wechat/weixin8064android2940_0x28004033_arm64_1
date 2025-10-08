package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import com.tencent.mm.ui.nk;

/* loaded from: classes6.dex */
public class x5 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264130d;

    public x5(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f264130d = walletCollectQrCodeUI;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        boolean z17 = i16 > 0;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264130d;
        walletCollectQrCodeUI.Q = z17;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = walletCollectQrCodeUI.f91017J;
        if (o3Var == null || !o3Var.h()) {
            return;
        }
        int i17 = nk.b(walletCollectQrCodeUI.getContext()).y;
        if (i16 > 0) {
            if (i16 * 2 < i17) {
                walletCollectQrCodeUI.f91017J.t((i17 - is4.a.b(walletCollectQrCodeUI.getContext(), 56)) - i16);
            }
        } else if (walletCollectQrCodeUI.R) {
            walletCollectQrCodeUI.f91017J.t(walletCollectQrCodeUI.P);
        } else {
            walletCollectQrCodeUI.f91017J.t(walletCollectQrCodeUI.N);
        }
    }
}
