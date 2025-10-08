package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import wq4.yv3;

/* loaded from: classes9.dex */
public class p1 implements View.OnScrollChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168297a;

    public p1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168297a = walletLqtDetailUI;
    }

    @Override // android.view.View.OnScrollChangeListener
    public void onScrollChange(View view, int i16, int i17, int i18, int i19) {
        je0.b bVar = new je0.b();
        bVar.c(view);
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$3", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", this, bVar.a());
        int i26 = WalletLqtDetailUI.L1;
        WalletLqtDetailUI walletLqtDetailUI = this.f168297a;
        if (!walletLqtDetailUI.U6()) {
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$3", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
            return;
        }
        int i27 = 0;
        while (true) {
            if (i27 >= walletLqtDetailUI.f167923g.f414921v1.size()) {
                i27 = -1;
                break;
            } else if (((yv3) walletLqtDetailUI.f167923g.f414921v1.get(i27)).f415565g == 2) {
                break;
            } else {
                i27++;
            }
        }
        if (i27 == -1) {
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$3", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "index is %d", Integer.valueOf(i27));
        ViewGroup viewGroup = (ViewGroup) walletLqtDetailUI.A.getChildAt(i27 + 1).findViewById(R.id.iwx);
        if (viewGroup != null) {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            if (iArr[1] + viewGroup.getHeight() <= nk.b(walletLqtDetailUI.getContext()).y && !walletLqtDetailUI.f167936r1) {
                walletLqtDetailUI.f167936r1 = true;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29559, "5", Long.valueOf(System.currentTimeMillis()));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "view group is null", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$3", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
    }
}
