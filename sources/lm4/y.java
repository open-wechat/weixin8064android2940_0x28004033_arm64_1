package lm4;

import android.view.View;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditOpenResultUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditOpenResultUI f298794d;

    public y(WalletWXCreditOpenResultUI walletWXCreditOpenResultUI) {
        this.f298794d = walletWXCreditOpenResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditOpenResultUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WalletWXCreditOpenResultUI.f178336f;
        WalletWXCreditOpenResultUI walletWXCreditOpenResultUI = this.f298794d;
        walletWXCreditOpenResultUI.getNetController().d(Boolean.valueOf(walletWXCreditOpenResultUI.f178337e.isChecked()));
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditOpenResultUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
