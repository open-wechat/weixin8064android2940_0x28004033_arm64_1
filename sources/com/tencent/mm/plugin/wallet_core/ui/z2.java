package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class z2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardImportUI f170786d;

    public z2(WalletCardImportUI walletCardImportUI) {
        this.f170786d = walletCardImportUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardImportUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        WalletCardImportUI walletCardImportUI = this.f170786d;
        linkedList.add(walletCardImportUI.getString(R.string.kh2));
        linkedList2.add(0);
        ElementQuery elementQuery = walletCardImportUI.A;
        if (elementQuery != null && elementQuery.M) {
            linkedList.add(walletCardImportUI.getString(R.string.kh1));
            linkedList2.add(1);
        }
        tw4.e1.c(this.f170786d, "", linkedList, linkedList2, "", new y2(this));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardImportUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
