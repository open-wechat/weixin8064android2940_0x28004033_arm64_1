package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class k1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameInputAddressUI f169385d;

    public k1(WcPayRealnameInputAddressUI wcPayRealnameInputAddressUI) {
        this.f169385d = wcPayRealnameInputAddressUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameInputAddressUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WcPayRealnameInputAddressUI.f169227u;
        WcPayRealnameInputAddressUI wcPayRealnameInputAddressUI = this.f169385d;
        wcPayRealnameInputAddressUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameInputAddressUI", "go to select address ui", null);
        Intent intent = new Intent();
        intent.putExtra("GetAddress", true);
        intent.putExtra("ShowSelectedLocation", false);
        intent.putExtra("IsRealNameVerifyScene", true);
        intent.putExtra("IsNeedShowSearchBar", true);
        ArrayList<String> arrayList2 = wcPayRealnameInputAddressUI.f169240t;
        if (!arrayList2.isEmpty()) {
            intent.putStringArrayListExtra("BlockedCountries", arrayList2);
        }
        oq4.l.v(wcPayRealnameInputAddressUI.getContext(), ".ui.tools.MultiStageCitySelectUI", intent, wcPayRealnameInputAddressUI.f169232i);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameInputAddressUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
