package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ba4;

/* loaded from: classes10.dex */
public class g4 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ba4 f263931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263932e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(WalletCollectQrCodeUI walletCollectQrCodeUI, ba4 ba4Var) {
        super(false);
        this.f263932e = walletCollectQrCodeUI;
        this.f263931d = ba4Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ba4 ba4Var = this.f263931d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "mBottomEntranceLayout setonClick item.type:%s", Integer.valueOf(ba4Var.f395389d));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263932e;
        g0Var.c(25983, 16, Integer.valueOf(walletCollectQrCodeUI.f91018e));
        int i16 = ba4Var.f395389d;
        if (i16 == 2) {
            com.tencent.mm.wallet_core.ui.r1.Y(walletCollectQrCodeUI.getContext(), ba4Var.f395391f, false);
            return;
        }
        if (i16 != 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "unknow type", null);
            return;
        }
        String str = ba4Var.f395392g;
        String str2 = ba4Var.f395393h;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        com.tencent.mm.wallet_core.ui.r1.d0(str, str2, 0, 1072);
    }
}
