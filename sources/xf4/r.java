package xf4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.WalletSwitchVerifyPhoneUI;
import com.tencent.mm.plugin.wallet_core.ui.view.SwitchPhoneItemGroupView;
import com.tencent.mm.plugin.wallet_core.ui.view.SwitchPhoneItemView;
import com.tencent.mm.plugin.wallet_core.ui.z8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.lc;

/* loaded from: classes10.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwitchPhoneItemGroupView f423132d;

    public r(SwitchPhoneItemGroupView switchPhoneItemGroupView) {
        this.f423132d = switchPhoneItemGroupView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/SwitchPhoneItemGroupView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SwitchPhoneItemGroupView switchPhoneItemGroupView = this.f423132d;
        Iterator it = ((ArrayList) switchPhoneItemGroupView.f170661d).iterator();
        while (it.hasNext()) {
            ((SwitchPhoneItemView) it.next()).f170666f.setImageResource(R.raw.radio_off);
        }
        ((SwitchPhoneItemView) view).f170666f.setImageResource(R.raw.radio_on);
        s sVar = switchPhoneItemGroupView.f170662e;
        if (sVar != null) {
            z8 z8Var = (z8) sVar;
            z8Var.getClass();
            if (view.getTag() != null) {
                int iIntValue = ((Integer) view.getTag()).intValue();
                WalletSwitchVerifyPhoneUI walletSwitchVerifyPhoneUI = z8Var.f170801a;
                if (iIntValue == -1) {
                    m2.j("MicroMsg.WalletSwitchVerifyPhoneUI", "do bind new card", null);
                    int i16 = WalletSwitchVerifyPhoneUI.f170070h;
                    walletSwitchVerifyPhoneUI.getInput().putBoolean("key_is_changing_balance_phone_num", true);
                    walletSwitchVerifyPhoneUI.getInput().putInt("key_pay_flag", 2);
                    com.tencent.mm.wallet_core.a.d(walletSwitchVerifyPhoneUI, walletSwitchVerifyPhoneUI.getInput());
                } else if (iIntValue == -2) {
                    m2.j("MicroMsg.WalletSwitchVerifyPhoneUI", "do verify idcard tail", null);
                    walletSwitchVerifyPhoneUI.getInput().putBoolean("key_forward_to_id_verify", true);
                    com.tencent.mm.wallet_core.a.d(walletSwitchVerifyPhoneUI, walletSwitchVerifyPhoneUI.getInput());
                } else {
                    lc lcVar = (lc) ((LinkedList) walletSwitchVerifyPhoneUI.f170072f).get(iIntValue);
                    walletSwitchVerifyPhoneUI.getInput().putBoolean("key_balance_change_phone_need_confirm_phone", false);
                    walletSwitchVerifyPhoneUI.getInput().putBoolean("key_forward_to_id_verify", false);
                    m2.j("MicroMsg.WalletSwitchVerifyPhoneUI", "select wx phone: %s", Boolean.valueOf(lcVar.f403938d.equals("wx")));
                    walletSwitchVerifyPhoneUI.getNetController().d(lcVar);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/SwitchPhoneItemGroupView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
