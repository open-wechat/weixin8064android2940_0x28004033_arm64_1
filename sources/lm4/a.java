package lm4;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.WalletCardSelectUI;
import com.tencent.mm.plugin.wxcredit.ui.WalletBindDepositUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBindDepositUI f298768d;

    public a(WalletBindDepositUI walletBindDepositUI) {
        this.f298768d = walletBindDepositUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletBindDepositUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletBindDepositUI walletBindDepositUI = this.f298768d;
        String text = walletBindDepositUI.f178299e.getText();
        if (x8.K0(text)) {
            ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletBindDepositUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (walletBindDepositUI.f178303i) {
            walletBindDepositUI.getNetController().f(text);
            walletBindDepositUI.f178303i = false;
        } else {
            Bundle bundle = new Bundle();
            bundle.putInt("key_support_bankcard", 1);
            bundle.putString("key_bank_type", walletBindDepositUI.f178304m.f169627s);
            bundle.putInt("key_bankcard_type", 1);
            com.tencent.mm.wallet_core.a.g(walletBindDepositUI).E(walletBindDepositUI, WalletCardSelectUI.class, bundle, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletBindDepositUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
