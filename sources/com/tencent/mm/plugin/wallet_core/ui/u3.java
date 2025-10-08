package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class u3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCheckPwdUI f170600d;

    public u3(WalletCheckPwdUI walletCheckPwdUI) {
        this.f170600d = walletCheckPwdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCheckPwdUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WalletCheckPwdUI.C;
        WalletCheckPwdUI walletCheckPwdUI = this.f170600d;
        walletCheckPwdUI.L6();
        if (walletCheckPwdUI.f169958s == 0) {
            walletCheckPwdUI.f169958s = 1;
            walletCheckPwdUI.M6();
        } else {
            walletCheckPwdUI.f169958s = 0;
        }
        walletCheckPwdUI.Q6();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCheckPwdUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
