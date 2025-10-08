package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o9.i f168263d;

    public n1(WalletLqtDetailUI walletLqtDetailUI, o9.i iVar) {
        this.f168263d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$38", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168263d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$38", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
