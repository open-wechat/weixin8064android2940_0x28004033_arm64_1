package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class g2 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectBankcardModeUI f167865d;

    public g2(WalletSelectBankcardModeUI walletSelectBankcardModeUI) {
        this.f167865d = walletSelectBankcardModeUI;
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
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/WalletSelectBankcardModeUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        WalletSelectBankcardModeUI walletSelectBankcardModeUI = this.f167865d;
        walletSelectBankcardModeUI.f167829m = i16;
        walletSelectBankcardModeUI.f167825f.notifyDataSetChanged();
        Intent intent = new Intent();
        intent.putExtra("key_select_index", i16);
        walletSelectBankcardModeUI.setResult(-1, intent);
        m2.j("MicroMsg.WalletSelectBankcardModeUI", "onItemClick pos is " + i16, null);
        walletSelectBankcardModeUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/WalletSelectBankcardModeUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
