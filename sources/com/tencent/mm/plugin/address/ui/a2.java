package com.tencent.mm.plugin.address.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70142d;

    public a2(WalletAddAddressUI walletAddAddressUI) {
        this.f70142d = walletAddAddressUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletAddAddressUI walletAddAddressUI = this.f70142d;
        m1 m1Var = walletAddAddressUI.f70097g;
        if (m1Var != null) {
            kotlin.jvm.internal.o.d(m1Var);
            if (m1Var.isShowing()) {
                ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        m1 m1Var2 = walletAddAddressUI.f70097g;
        if (m1Var2 != null) {
            m1Var2.dismiss();
        }
        AppCompatActivity context = walletAddAddressUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        AddrItemView addrItemView = walletAddAddressUI.f70113z;
        if (addrItemView == null) {
            kotlin.jvm.internal.o.o("addrRegion");
            throw null;
        }
        String text = addrItemView.getText();
        y1 y1Var = new y1(walletAddAddressUI);
        o01.f0 f0VarFa = m01.l.fa();
        kotlin.jvm.internal.o.f(f0VarFa, "getWalletAddr(...)");
        walletAddAddressUI.f70097g = new m1(context, text, y1Var, Integer.MAX_VALUE, f0VarFa, true, new z1(walletAddAddressUI));
        m1 m1Var3 = walletAddAddressUI.f70097g;
        if (m1Var3 != null) {
            m1Var3.show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
