package lm4;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditChangeAmountUI f298780d;

    public k(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        this.f298780d = walletWXCreditChangeAmountUI;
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
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI = this.f298780d;
        walletWXCreditChangeAmountUI.dismissDialog(1);
        if (walletWXCreditChangeAmountUI.f178313m) {
            walletWXCreditChangeAmountUI.f178310g.f291553a = 0;
            walletWXCreditChangeAmountUI.f178310g = (km4.l) ((ArrayList) walletWXCreditChangeAmountUI.f178309f).get(i16);
            walletWXCreditChangeAmountUI.f178310g.f291553a = 1;
        } else {
            walletWXCreditChangeAmountUI.f178311h.f291553a = 0;
            walletWXCreditChangeAmountUI.f178311h = (km4.l) ((ArrayList) walletWXCreditChangeAmountUI.f178309f).get(i16);
            walletWXCreditChangeAmountUI.f178311h.f291553a = 2;
        }
        walletWXCreditChangeAmountUI.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
