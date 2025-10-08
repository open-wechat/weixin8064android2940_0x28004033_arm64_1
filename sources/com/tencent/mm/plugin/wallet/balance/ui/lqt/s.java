package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.za5;

/* loaded from: classes10.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtArriveTimeLayout f168343d;

    public s(WalletLqtArriveTimeLayout walletLqtArriveTimeLayout) {
        this.f168343d = walletLqtArriveTimeLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtArriveTimeLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtArriveTimeLayout walletLqtArriveTimeLayout = this.f168343d;
        Iterator it = ((ArrayList) walletLqtArriveTimeLayout.f167898e).iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() != null && ((u) weakReference.get()).f168369c.isEnabled()) {
                ((u) weakReference.get()).f168369c.setChecked(false);
            }
        }
        u uVar = (u) view.getTag();
        List list = walletLqtArriveTimeLayout.f167897d;
        if (list == null || ((ArrayList) list).size() <= uVar.f168371e) {
            walletLqtArriveTimeLayout.f167899f = null;
        } else {
            uVar.f168369c.setChecked(true);
            walletLqtArriveTimeLayout.f167899f = (za5) ((ArrayList) walletLqtArriveTimeLayout.f167897d).get(uVar.f168371e);
        }
        walletLqtArriveTimeLayout.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtArriveTimeLayout", "click item: %s, %s", Integer.valueOf(uVar.f168371e), uVar.f168367a.getText());
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtArriveTimeLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
