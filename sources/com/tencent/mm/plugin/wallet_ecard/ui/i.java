package com.tencent.mm.plugin.wallet_ecard.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletECardElementInputUI f171010d;

    public i(WalletECardElementInputUI walletECardElementInputUI) {
        this.f171010d = walletECardElementInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_ecard/ui/WalletECardElementInputUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletECardElementInputUI walletECardElementInputUI = this.f171010d;
        m2.j("MicroMsg.WalletECardElementInputUI", "goto next: %s", walletECardElementInputUI.f170987f.f169627s);
        walletECardElementInputUI.getNetController().d(walletECardElementInputUI.f170987f);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_ecard/ui/WalletECardElementInputUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
