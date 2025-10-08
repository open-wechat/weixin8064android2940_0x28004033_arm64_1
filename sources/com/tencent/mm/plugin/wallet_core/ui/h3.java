package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardSelectUI f170269d;

    public h3(WalletCardSelectUI walletCardSelectUI) {
        this.f170269d = walletCardSelectUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardSelectUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WalletCardSelectUI.f169929t;
        this.f170269d.L6(true);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardSelectUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
