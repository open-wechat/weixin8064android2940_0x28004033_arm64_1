package lm4;

import android.view.View;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditChangeAmountUI f298776d;

    public g(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        this.f298776d = walletWXCreditChangeAmountUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI = this.f298776d;
        walletWXCreditChangeAmountUI.f178313m = true;
        WalletWXCreditChangeAmountUI.L6(walletWXCreditChangeAmountUI);
        walletWXCreditChangeAmountUI.showDialog(1);
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
