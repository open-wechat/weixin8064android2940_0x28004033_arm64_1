package lm4;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class l implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditChangeAmountUI f298781d;

    public l(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        this.f298781d = walletWXCreditChangeAmountUI;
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
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI = this.f298781d;
        walletWXCreditChangeAmountUI.dismissDialog(2);
        if (walletWXCreditChangeAmountUI.f178314n) {
            if (i16 == 0) {
                walletWXCreditChangeAmountUI.f178310g.f291555c = "Y";
            } else {
                walletWXCreditChangeAmountUI.f178310g.f291555c = "N";
            }
        } else if (i16 == 0) {
            walletWXCreditChangeAmountUI.f178311h.f291555c = "Y";
        } else {
            walletWXCreditChangeAmountUI.f178311h.f291555c = "N";
        }
        walletWXCreditChangeAmountUI.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
