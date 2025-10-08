package com.tencent.mm.plugin.wallet_core.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.picker.CustomDatePickerNew;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes10.dex */
public class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170535d;

    public p2(WalletCardElementUI walletCardElementUI) {
        this.f170535d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletCardElementUI walletCardElementUI = this.f170535d;
        com.tencent.mm.ui.widget.picker.o oVar = new com.tencent.mm.ui.widget.picker.o(walletCardElementUI.getContext());
        oVar.f198901o = new o2(this, oVar);
        Calendar calendar = Calendar.getInstance();
        int i16 = calendar.get(1);
        int i17 = calendar.get(2) + 1;
        int i18 = calendar.get(5);
        oVar.f(i16, i17, i18);
        oVar.e(i16 + 200, 12, 31);
        CustomDatePickerNew customDatePickerNew = oVar.f198900n;
        if (customDatePickerNew != null) {
            customDatePickerNew.setLongTermYear(true);
        }
        String string = walletCardElementUI.I.getContentEt().getText().toString();
        if (walletCardElementUI.S1 <= 0 || walletCardElementUI.T1 <= 0 || walletCardElementUI.U1 <= 0) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string) && string.length() == 8) {
                walletCardElementUI.S1 = com.tencent.mm.sdk.platformtools.x8.O(string.substring(0, 4), i16);
                walletCardElementUI.T1 = com.tencent.mm.sdk.platformtools.x8.O(string.substring(4, 6), i17);
                walletCardElementUI.U1 = com.tencent.mm.sdk.platformtools.x8.O(string.substring(6, 8), i18);
            } else if (string.equals(walletCardElementUI.getString(R.string.l48))) {
                walletCardElementUI.S1 = 9999;
                walletCardElementUI.T1 = 12;
                walletCardElementUI.U1 = 31;
            }
        }
        int i19 = walletCardElementUI.S1;
        if (i19 == 9999) {
            oVar.d(1, 1, 1);
        } else {
            oVar.d(i19, walletCardElementUI.T1, walletCardElementUI.U1);
        }
        oVar.h();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
