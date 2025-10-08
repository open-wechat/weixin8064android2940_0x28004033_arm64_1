package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class p6 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoOldUI f170539a;

    public p6(WalletOrderInfoOldUI walletOrderInfoOldUI) {
        this.f170539a = walletOrderInfoOldUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        WalletOrderInfoOldUI walletOrderInfoOldUI = this.f170539a;
        walletOrderInfoOldUI.D = false;
        walletOrderInfoOldUI.getClass();
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:null"));
        intent.addFlags(268435456);
        WalletOrderInfoOldUI walletOrderInfoOldUI2 = this.f170539a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(walletOrderInfoOldUI2, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$7", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        walletOrderInfoOldUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(walletOrderInfoOldUI2, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$7", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
