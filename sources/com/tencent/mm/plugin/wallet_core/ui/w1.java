package com.tencent.mm.plugin.wallet_core.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class w1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170725d;

    public w1(WalletCardElementUI walletCardElementUI) {
        this.f170725d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        int i16;
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletCardElementUI walletCardElementUI = this.f170725d;
        com.tencent.mm.ui.widget.picker.o oVar = new com.tencent.mm.ui.widget.picker.o(walletCardElementUI.getContext());
        oVar.f198901o = new v1(this, oVar);
        int i18 = walletCardElementUI.Y1;
        if (i18 > 0 && (i16 = walletCardElementUI.Z1) > 0 && (i17 = walletCardElementUI.f169864a2) > 0) {
            oVar.d(i18, i16, i17);
        }
        oVar.h();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
