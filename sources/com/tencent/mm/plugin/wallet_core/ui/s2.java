package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class s2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170575d;

    public s2(WalletCardElementUI walletCardElementUI) {
        this.f170575d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("GetAddress", true);
        intent.putExtra("ShowSelectedLocation", false);
        WalletCardElementUI walletCardElementUI = this.f170575d;
        int i16 = walletCardElementUI.X.I;
        ht4.e0 e0Var = Bankcard.f169543t3;
        if (!((i16 & 2) > 0)) {
            intent.putExtra("IsRealNameVerifyScene", true);
            intent.putExtra("IsNeedShowSearchBar", true);
        }
        String[] strArr = walletCardElementUI.F1;
        if (strArr != null && strArr.length > 0) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            arrayList2.addAll(Arrays.asList(walletCardElementUI.F1));
            arrayList2.remove("CN");
            arrayList2.remove("TW");
            arrayList2.remove("HK");
            arrayList2.remove("MO");
            intent.putStringArrayListExtra("BlockedCountries", arrayList2);
        }
        oq4.l.v(walletCardElementUI.getContext(), ".ui.tools.MultiStageCitySelectUI", intent, 4);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
