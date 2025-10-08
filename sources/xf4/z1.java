package xf4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class z1 implements x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletSuccPageAwardWidget f423207a;

    public z1(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        this.f423207a = walletSuccPageAwardWidget;
    }

    public void a(boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        WalletSuccPageAwardWidget walletSuccPageAwardWidget = this.f423207a;
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "onStartShakeOrClick, isShake: %s, isClickH5OrTinyApp: %s", boolValueOf, Boolean.valueOf(walletSuccPageAwardWidget.f170712u));
        if (z16) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[2];
            objArr[0] = 4;
            objArr[1] = Integer.valueOf(walletSuccPageAwardWidget.f170712u ? 2 : 1);
            g0Var.c(15225, objArr);
        } else {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[2];
            objArr2[0] = 7;
            objArr2[1] = Integer.valueOf(walletSuccPageAwardWidget.f170712u ? 2 : 1);
            g0Var2.c(15225, objArr2);
        }
        walletSuccPageAwardWidget.f170706o.setShakeHintWording(walletSuccPageAwardWidget.getContext().getString(R.string.kzy));
        walletSuccPageAwardWidget.f170706o.setShakeHintWordingColor(walletSuccPageAwardWidget.getResources().getColor(R.color.f35705jj));
        WalletSuccPageAwardWidget.b(walletSuccPageAwardWidget, 2, false);
        walletSuccPageAwardWidget.f170713v = true;
    }
}
