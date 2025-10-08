package lm4;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditOpenNotifyUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditOpenNotifyUI f298793d;

    public x(WalletWXCreditOpenNotifyUI walletWXCreditOpenNotifyUI) {
        this.f298793d = walletWXCreditOpenNotifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditOpenNotifyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        WalletWXCreditOpenNotifyUI walletWXCreditOpenNotifyUI = this.f298793d;
        bundle.putParcelable("key_bankcard", walletWXCreditOpenNotifyUI.getInput().getParcelable("key_bankcard"));
        com.tencent.mm.wallet_core.a.j(walletWXCreditOpenNotifyUI, jm4.c.class, bundle, null);
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditOpenNotifyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
