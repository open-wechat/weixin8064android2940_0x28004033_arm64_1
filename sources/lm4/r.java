package lm4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditDetailUI;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditDetailUI f298787d;

    public r(WalletWXCreditDetailUI walletWXCreditDetailUI) {
        this.f298787d = walletWXCreditDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        km4.k kVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditDetailUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        WalletWXCreditDetailUI walletWXCreditDetailUI = this.f298787d;
        if (id6 == R.id.pfm) {
            km4.k kVar2 = walletWXCreditDetailUI.f178330n;
            if (kVar2 != null) {
                r1.f0(walletWXCreditDetailUI, kVar2.f291552n.f291538a);
            }
        } else if (view.getId() == R.id.pfk && (kVar = walletWXCreditDetailUI.f178330n) != null) {
            r1.Y(walletWXCreditDetailUI, kVar.f291551m, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditDetailUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
