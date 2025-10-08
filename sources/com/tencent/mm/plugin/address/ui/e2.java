package com.tencent.mm.plugin.address.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class e2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70168d;

    public e2(WalletAddAddressUI walletAddAddressUI) {
        this.f70168d = walletAddAddressUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WalletAddAddressUI.G;
        WalletAddAddressUI walletAddAddressUI = this.f70168d;
        if (!walletAddAddressUI.O6()) {
            ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        q01.b bVarN6 = walletAddAddressUI.N6();
        m01.l.fa().i();
        if (walletAddAddressUI.f70095e != 0) {
            kotlinx.coroutines.l.d(us4.m.b(walletAddAddressUI), null, null, new o01.d0(WalletAddAddressUI.L6(walletAddAddressUI, bVarN6), new c2(walletAddAddressUI), null), 3, null);
        } else {
            kotlinx.coroutines.l.d(us4.m.b(walletAddAddressUI), null, null, new o01.a0(WalletAddAddressUI.L6(walletAddAddressUI, bVarN6), new d2(walletAddAddressUI), null), 3, null);
        }
        com.tencent.mm.plugin.report.service.c1.e(4, 7);
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
