package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class e5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLqtSaveFetchFinishProgressNewUI f168140d;

    public e5(WalletLqtSaveFetchFinishProgressNewUI walletLqtSaveFetchFinishProgressNewUI) {
        this.f168140d = walletLqtSaveFetchFinishProgressNewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishProgressNewUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168140d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishProgressNewUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
