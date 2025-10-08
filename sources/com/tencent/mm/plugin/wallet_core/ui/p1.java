package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class p1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBindCardResultUI f170534d;

    public p1(WalletBindCardResultUI walletBindCardResultUI) {
        this.f170534d = walletBindCardResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletBindCardResultUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "click activity layout", null);
        WalletBindCardResultUI.L6(this.f170534d);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletBindCardResultUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
