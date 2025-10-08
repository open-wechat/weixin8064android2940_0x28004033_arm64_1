package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e3 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardSelectUI f170214d;

    public e3(WalletCardSelectUI walletCardSelectUI) {
        this.f170214d = walletCardSelectUI;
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
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardSelectUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        WalletCardSelectUI walletCardSelectUI = this.f170214d;
        ElementQuery elementQuery = (ElementQuery) walletCardSelectUI.f169940r.f170368e.get(i16);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(elementQuery.f169633y)) {
            tw4.e1.F(walletCardSelectUI, elementQuery.f169633y, null, true, null);
            ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardSelectUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (elementQuery.b()) {
            walletCardSelectUI.f169937o = i16;
        } else {
            walletCardSelectUI.f169938p = i16;
        }
        walletCardSelectUI.enableOptionMenu(true);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardSelectUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
