package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckedTextView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c3 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCardImportUI f170139d;

    public c3(WalletCardImportUI walletCardImportUI) {
        this.f170139d = walletCardImportUI;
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
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardImportUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        WalletCardImportUI walletCardImportUI = this.f170139d;
        walletCardImportUI.dismissDialog(1);
        int iIntValue = ((Integer) walletCardImportUI.A.a().get(i16)).intValue();
        if (walletCardImportUI.K != iIntValue) {
            walletCardImportUI.K = iIntValue;
            walletCardImportUI.f169916n.setText(((CheckedTextView) view).getText().toString());
            WalletFormView walletFormView = walletCardImportUI.f169917o;
            int i17 = walletCardImportUI.K;
            walletCardImportUI.getClass();
            aa5.b logicDelegate = walletFormView.getLogicDelegate();
            if (logicDelegate instanceof z95.n) {
                ((z95.n) logicDelegate).f(i17);
            }
            walletCardImportUI.f169917o.d();
            walletCardImportUI.O6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardImportUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
