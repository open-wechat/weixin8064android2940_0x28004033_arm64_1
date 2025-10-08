package com.tencent.mm.plugin.wallet_core.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes10.dex */
public class n2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170471d;

    public n2(WalletCardElementUI walletCardElementUI) {
        this.f170471d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        int i16;
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletCardElementUI walletCardElementUI = this.f170471d;
        com.tencent.mm.ui.widget.picker.o oVar = new com.tencent.mm.ui.widget.picker.o(walletCardElementUI.getContext());
        oVar.f198901o = new m2(this, oVar);
        Calendar calendar = Calendar.getInstance();
        int i18 = calendar.get(1);
        int i19 = calendar.get(2) + 1;
        int i26 = calendar.get(5);
        oVar.e(i18, i19, i26);
        String string = walletCardElementUI.H.getContentEt().getText().toString();
        int i27 = walletCardElementUI.V1;
        if (i27 > 0 && (i16 = walletCardElementUI.W1) > 0 && (i17 = walletCardElementUI.X1) > 0) {
            oVar.d(i27, i16, i17);
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(string) && string.length() == 8) {
            walletCardElementUI.V1 = com.tencent.mm.sdk.platformtools.x8.O(string.substring(0, 4), i18);
            walletCardElementUI.W1 = com.tencent.mm.sdk.platformtools.x8.O(string.substring(4, 6), i19);
            walletCardElementUI.X1 = com.tencent.mm.sdk.platformtools.x8.O(string.substring(6, 8), i26);
            oVar.d(walletCardElementUI.V1, walletCardElementUI.W1, walletCardElementUI.X1);
        }
        oVar.h();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
