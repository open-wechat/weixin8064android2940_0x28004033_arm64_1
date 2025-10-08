package lm4;

import android.view.View;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditErrDetailUI;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditErrDetailUI f298790d;

    public u(WalletWXCreditErrDetailUI walletWXCreditErrDetailUI) {
        this.f298790d = walletWXCreditErrDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditErrDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletWXCreditErrDetailUI walletWXCreditErrDetailUI = this.f298790d;
        r1.Y(walletWXCreditErrDetailUI, walletWXCreditErrDetailUI.f178334f, false);
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditErrDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
