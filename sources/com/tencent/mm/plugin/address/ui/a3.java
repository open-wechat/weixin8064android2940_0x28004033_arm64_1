package com.tencent.mm.plugin.address.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class a3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectAddrUI f70143d;

    public a3(WalletSelectAddrUI walletSelectAddrUI) {
        this.f70143d = walletSelectAddrUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WalletSelectAddrUI.A;
        this.f70143d.L6(0, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
