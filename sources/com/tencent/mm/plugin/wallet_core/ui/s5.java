package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class s5 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170580a;

    public s5(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        this.f170580a = walletOrderInfoNewUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        int i17 = WalletOrderInfoNewUI.V1;
        this.f170580a.getClass();
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:null"));
        intent.addFlags(268435456);
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170580a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(walletOrderInfoNewUI, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoNewUI$26", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        walletOrderInfoNewUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(walletOrderInfoNewUI, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoNewUI$26", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
