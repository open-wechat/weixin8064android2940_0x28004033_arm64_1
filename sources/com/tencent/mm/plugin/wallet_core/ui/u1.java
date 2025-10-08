package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class u1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170598d;

    public u1(WalletCardElementUI walletCardElementUI) {
        this.f170598d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletCardElementUI walletCardElementUI = this.f170598d;
        Intent intent = new Intent(walletCardElementUI.getContext(), (Class<?>) WalletSelectProfessionUI.class);
        intent.putExtra("key_profession_list", walletCardElementUI.K1);
        walletCardElementUI.startActivityForResult(intent, 5);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
