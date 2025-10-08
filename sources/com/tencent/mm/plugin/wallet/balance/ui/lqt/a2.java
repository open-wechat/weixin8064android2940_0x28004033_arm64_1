package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;
import wq4.qi4;

/* loaded from: classes6.dex */
public class a2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168071d;

    public a2(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168071d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$45", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtDetailUI walletLqtDetailUI = this.f168071d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "click security entry, url type is : %d", Integer.valueOf(walletLqtDetailUI.f167923g.Z.f408299h));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(17084, 21);
        qi4 qi4Var = walletLqtDetailUI.f167923g.Z;
        int i16 = qi4Var.f408299h;
        if (i16 == 2) {
            String str = qi4Var.f408297f;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "jump to h5 with url : %s", str);
            com.tencent.mm.wallet_core.ui.r1.a0(walletLqtDetailUI, str, false);
        } else if (i16 == 3) {
            String str2 = qi4Var.f408300i;
            String str3 = qi4Var.f408297f;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "jump to tinyapp with username : %s, path : %s", str2, str3);
            com.tencent.mm.wallet_core.ui.r1.d0(str2, str3, 0, 1061);
        }
        if (walletLqtDetailUI.f167949x1.getVisibility() == 0) {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_PAY_LQT_SECURITY_REDDOT_TIME_INT_SYNC, -1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "report click security reddot", null);
            g0Var.c(17084, 23);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$45", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
