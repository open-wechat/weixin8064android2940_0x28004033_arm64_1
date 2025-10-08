package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class z0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletRealNameVerifyUI f169517d;

    public z0(WalletRealNameVerifyUI walletRealNameVerifyUI) {
        this.f169517d = walletRealNameVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WalletRealNameVerifyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("GetAddress", true);
        intent.putExtra("ShowSelectedLocation", false);
        intent.putExtra("IsRealNameVerifyScene", true);
        intent.putExtra("IsNeedShowSearchBar", true);
        oq4.l.v(this.f169517d.getContext(), ".ui.tools.MultiStageCitySelectUI", intent, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WalletRealNameVerifyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
