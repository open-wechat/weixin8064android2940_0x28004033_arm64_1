package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;
import wq4.p85;

/* loaded from: classes10.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LqtSaveKeyboardToolBarLayout f168194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p85 f168195e;

    public j(LqtSaveKeyboardToolBarLayout lqtSaveKeyboardToolBarLayout, p85 p85Var) {
        this.f168194d = lqtSaveKeyboardToolBarLayout;
        this.f168195e = p85Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/LqtSaveKeyboardToolBarLayout$getAmountTextView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i onSelectAmount = this.f168194d.getOnSelectAmount();
        if (onSelectAmount != null) {
            int i16 = this.f168195e.f407187d;
            int i17 = WalletLqtSaveFetchUI.L1;
            WalletLqtSaveFetchUI walletLqtSaveFetchUI = ((WalletLqtSaveFetchUI$$a) onSelectAmount).f168062a;
            walletLqtSaveFetchUI.getClass();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 34, Integer.valueOf(i16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "keyboard toolbar select amount: %d", Integer.valueOf(i16));
            if (i16 % 100 == 0) {
                walletLqtSaveFetchUI.f168032i.setText(String.valueOf(i16 / 100));
            } else {
                walletLqtSaveFetchUI.f168032i.setText(com.tencent.mm.wallet_core.ui.r1.o(i16 / 100.0d));
            }
            walletLqtSaveFetchUI.f168032i.getContentEt().requestFocus();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/LqtSaveKeyboardToolBarLayout$getAmountTextView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
