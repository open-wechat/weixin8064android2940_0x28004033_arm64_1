package lm4;

import android.view.View;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditChangeAmountUI f298777d;

    public h(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        this.f298777d = walletWXCreditChangeAmountUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI = this.f298777d;
        walletWXCreditChangeAmountUI.f178313m = false;
        WalletWXCreditChangeAmountUI.L6(walletWXCreditChangeAmountUI);
        walletWXCreditChangeAmountUI.showDialog(1);
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
