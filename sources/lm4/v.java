package lm4;

import android.view.View;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditErrDetailUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditErrDetailUI f298791d;

    public v(WalletWXCreditErrDetailUI walletWXCreditErrDetailUI) {
        this.f298791d = walletWXCreditErrDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditErrDetailUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletWXCreditErrDetailUI walletWXCreditErrDetailUI = this.f298791d;
        com.tencent.mm.wallet_core.a.d(walletWXCreditErrDetailUI, walletWXCreditErrDetailUI.getInput());
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditErrDetailUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
