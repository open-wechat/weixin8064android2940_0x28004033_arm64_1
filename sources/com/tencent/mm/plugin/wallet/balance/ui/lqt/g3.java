package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168165d;

    public g3(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168165d = walletLqtPlanAddUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ye4.d dVar = this.f168165d.f167967p0;
        if (dVar != null) {
            dVar.c();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
