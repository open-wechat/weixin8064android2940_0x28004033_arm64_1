package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class s1 implements tw4.c1 {

    /* renamed from: a */
    public final /* synthetic */ WalletBindCardResultUI f170574a;

    public s1(WalletBindCardResultUI walletBindCardResultUI) {
        this.f170574a = walletBindCardResultUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        int i17 = WalletBindCardResultUI.H;
        this.f170574a.getClass();
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:null"));
        intent.addFlags(268435456);
        WalletBindCardResultUI walletBindCardResultUI = this.f170574a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(walletBindCardResultUI, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletBindCardResultUI$7", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        walletBindCardResultUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(walletBindCardResultUI, "com/tencent/mm/plugin/wallet_core/ui/WalletBindCardResultUI$7", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
