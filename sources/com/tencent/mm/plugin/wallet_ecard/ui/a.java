package com.tencent.mm.plugin.wallet_ecard.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Objects;
import wq4.qc;

/* loaded from: classes10.dex */
public class a implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletECardBindCardListUI f171000d;

    public a(WalletECardBindCardListUI walletECardBindCardListUI) {
        this.f171000d = walletECardBindCardListUI;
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
        ie0.a.b("com/tencent/mm/plugin/wallet_ecard/ui/WalletECardBindCardListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        m2.j("MicroMsg.WalletECardBindCardListUI", "position: %d", Integer.valueOf(i16));
        int itemViewType = adapterView.getAdapter().getItemViewType(i16);
        WalletECardBindCardListUI walletECardBindCardListUI = this.f171000d;
        Objects.requireNonNull(walletECardBindCardListUI.f170976h);
        if (itemViewType == 1) {
            int i17 = walletECardBindCardListUI.f170977i;
            walletECardBindCardListUI.L6();
        } else {
            qc qcVar = (qc) adapterView.getAdapter().getItem(i16);
            if (qcVar == null) {
                m2.s("MicroMsg.WalletECardBindCardListUI", "empty item", null);
                ie0.a.h(this, "com/tencent/mm/plugin/wallet_ecard/ui/WalletECardBindCardListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            walletECardBindCardListUI.getNetController().d(qcVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_ecard/ui/WalletECardBindCardListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
