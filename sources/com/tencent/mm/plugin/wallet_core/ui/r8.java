package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class r8 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectBankcardUI f170569d;

    public r8(WalletSelectBankcardUI walletSelectBankcardUI) {
        this.f170569d = walletSelectBankcardUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletSelectBankcardUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Bankcard bankcard = (Bankcard) adapterView.getItemAtPosition(i16);
        WalletSelectBankcardUI walletSelectBankcardUI = this.f170569d;
        if (bankcard != null) {
            WalletSelectBankcardUI walletSelectBankcardUI2 = this.f170569d;
            tw4.e1.J(walletSelectBankcardUI2, true, walletSelectBankcardUI2.getString(R.string.f49349kz2, bankcard.field_desc, bankcard.field_mobile), walletSelectBankcardUI.getString(R.string.f49351kz4), walletSelectBankcardUI.getString(R.string.f49348kz1), walletSelectBankcardUI.getString(R.string.f49350kz3), new p8(this, bankcard), new q8(this, bankcard));
        } else {
            walletSelectBankcardUI.getInput().putBoolean("key_balance_change_phone_need_confirm_phone", false);
            WalletSelectBankcardUI.L6(walletSelectBankcardUI, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletSelectBankcardUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
