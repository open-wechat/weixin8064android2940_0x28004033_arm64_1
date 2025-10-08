package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletChangeBankcardUI f168754d;

    public i(WalletChangeBankcardUI walletChangeBankcardUI) {
        this.f168754d = walletChangeBankcardUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletChangeBankcardUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168754d.dispatchKeyEvent(new KeyEvent(1, 4));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletChangeBankcardUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
