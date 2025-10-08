package com.tencent.mm.plugin.address.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletSelectAddrUI f70163d;

    public d3(WalletSelectAddrUI walletSelectAddrUI) {
        this.f70163d = walletSelectAddrUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletSelectAddrUI walletSelectAddrUI = this.f70163d;
        String string = walletSelectAddrUI.getString(R.string.fz, walletSelectAddrUI.f70130r.toString());
        WalletSelectAddrUI walletSelectAddrUI2 = this.f70163d;
        tw4.e1.J(walletSelectAddrUI, true, string, "", walletSelectAddrUI2.getString(R.string.g0), walletSelectAddrUI2.getString(R.string.sg), new c3(this), null);
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
