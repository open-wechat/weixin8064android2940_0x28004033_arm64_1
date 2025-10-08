package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class g5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f170254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170255e;

    public g5(WalletOrderInfoNewUI walletOrderInfoNewUI, String str) {
        this.f170255e = walletOrderInfoNewUI;
        this.f170254d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoNewUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170255e;
        String str = walletOrderInfoNewUI.f169997q;
        String str2 = this.f170254d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "leadViewInfo h5 url\uff1a%s\uff0cmTransactionId\uff1a%s", str2, str);
        com.tencent.mm.wallet_core.ui.r1.a0(walletOrderInfoNewUI, str2, true);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoNewUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
