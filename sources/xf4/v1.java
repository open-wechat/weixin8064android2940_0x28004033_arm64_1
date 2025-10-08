package xf4;

import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class v1 implements l1 {

    /* renamed from: a */
    public final /* synthetic */ WalletSuccPageAwardWidget f423191a;

    public v1(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        this.f423191a = walletSuccPageAwardWidget;
    }

    public void a(boolean z16) {
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "onStartScratchOrShake, isScratch: %s", Boolean.valueOf(z16));
        int i16 = z16 ? 1 : 2;
        WalletSuccPageAwardWidget walletSuccPageAwardWidget = this.f423191a;
        WalletSuccPageAwardWidget.b(walletSuccPageAwardWidget, i16, false);
        if (z16) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[2];
            objArr[0] = 5;
            objArr[1] = Integer.valueOf(walletSuccPageAwardWidget.f170712u ? 2 : 1);
            g0Var.c(15225, objArr);
        } else {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[2];
            objArr2[0] = 4;
            objArr2[1] = Integer.valueOf(walletSuccPageAwardWidget.f170712u ? 2 : 1);
            g0Var2.c(15225, objArr2);
        }
        walletSuccPageAwardWidget.f170713v = true;
    }
}
