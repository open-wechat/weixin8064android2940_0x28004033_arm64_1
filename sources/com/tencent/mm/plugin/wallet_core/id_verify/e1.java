package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class e1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletRealNameVerifyUI f169349d;

    public e1(WalletRealNameVerifyUI walletRealNameVerifyUI) {
        this.f169349d = walletRealNameVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WalletRealNameVerifyUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        WalletRealNameVerifyUI walletRealNameVerifyUI = this.f169349d;
        linkedList.add(walletRealNameVerifyUI.getString(R.string.kh2));
        linkedList2.add(0);
        ElementQuery elementQuery = walletRealNameVerifyUI.f169219p;
        if (elementQuery != null && elementQuery.M) {
            linkedList.add(walletRealNameVerifyUI.getString(R.string.kh1));
            linkedList2.add(1);
        }
        tw4.e1.c(this.f169349d, "", linkedList, linkedList2, "", new d1(this));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WalletRealNameVerifyUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
