package lm4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditOpenUI;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditOpenUI f298769d;

    public a0(WalletWXCreditOpenUI walletWXCreditOpenUI) {
        this.f298769d = walletWXCreditOpenUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditOpenUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletWXCreditOpenUI walletWXCreditOpenUI = this.f298769d;
        Bankcard bankcard = walletWXCreditOpenUI.f178339f;
        r1.U(walletWXCreditOpenUI, bankcard.field_bankcardType, bankcard.field_bankName, true, false);
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditOpenUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
