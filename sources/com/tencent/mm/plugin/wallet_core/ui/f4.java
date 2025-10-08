package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class f4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletConfirmCardIDUI f170234d;

    public f4(WalletConfirmCardIDUI walletConfirmCardIDUI) {
        this.f170234d = walletConfirmCardIDUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletConfirmCardIDUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f170234d.hideTenpayKB();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletConfirmCardIDUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
