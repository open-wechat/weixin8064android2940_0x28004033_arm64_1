package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.qi4;

/* loaded from: classes6.dex */
public class z1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168446d;

    public z1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168446d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$44", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtDetailUI walletLqtDetailUI = this.f168446d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "click middle banner with urltype : %d", Integer.valueOf(walletLqtDetailUI.f167923g.f414908p0.f408299h));
        qi4 qi4Var = walletLqtDetailUI.f167923g.f414908p0;
        int i16 = qi4Var.f408299h;
        if (i16 == 2) {
            String str = qi4Var.f408297f;
            if (!x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "open middle banner h5 with url : %s", str);
                com.tencent.mm.wallet_core.ui.r1.a0(walletLqtDetailUI, str, false);
            }
        } else if (i16 == 3) {
            String str2 = qi4Var.f408300i;
            if (!x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "open middle banner tinyapp with username : %s", str2);
                com.tencent.mm.wallet_core.ui.r1.d0(str2, walletLqtDetailUI.f167923g.f414908p0.f408297f, 0, 1061);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$44", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
