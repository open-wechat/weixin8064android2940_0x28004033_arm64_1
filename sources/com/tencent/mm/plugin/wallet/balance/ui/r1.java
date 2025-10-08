package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class r1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f168481d;

    public r1(WalletBalanceSaveUI walletBalanceSaveUI) {
        this.f168481d = walletBalanceSaveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceSaveUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ye4.d dVar = this.f168481d.f167816u;
        if (dVar != null) {
            dVar.c();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceSaveUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
