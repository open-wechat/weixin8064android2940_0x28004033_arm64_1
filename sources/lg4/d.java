package lg4;

import android.view.View;
import com.tencent.mm.plugin.wallet_payu.create.ui.WalletPayUStartOpenUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUStartOpenUI f298083d;

    public d(WalletPayUStartOpenUI walletPayUStartOpenUI) {
        this.f298083d = walletPayUStartOpenUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_payu/create/ui/WalletPayUStartOpenUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletPayUStartOpenUI walletPayUStartOpenUI = this.f298083d;
        if (walletPayUStartOpenUI.f171217e.getVisibility() == 0) {
            walletPayUStartOpenUI.getInput().putString("key_mobile", walletPayUStartOpenUI.f171221i);
            walletPayUStartOpenUI.getInput().putString("dial_code", walletPayUStartOpenUI.f171222m);
        }
        walletPayUStartOpenUI.getNetController().d(new Object[0]);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_payu/create/ui/WalletPayUStartOpenUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
