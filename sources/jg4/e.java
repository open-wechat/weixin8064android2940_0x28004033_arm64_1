package jg4;

import android.view.View;
import com.tencent.mm.plugin.wallet_payu.bind.model.NetScenePayUElementQuery$PayUBankcardElement;
import com.tencent.mm.plugin.wallet_payu.bind.ui.WalletPayUCardElementUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUCardElementUI f279847d;

    public e(WalletPayUCardElementUI walletPayUCardElementUI) {
        this.f279847d = walletPayUCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_payu/bind/ui/WalletPayUCardElementUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletPayUCardElementUI walletPayUCardElementUI = this.f279847d;
        NetScenePayUElementQuery$PayUBankcardElement netScenePayUElementQuery$PayUBankcardElement = (NetScenePayUElementQuery$PayUBankcardElement) walletPayUCardElementUI.f171209q.get(walletPayUCardElementUI.f171200e.getText());
        if (netScenePayUElementQuery$PayUBankcardElement == null) {
            m2.e("MicroMsg.WalletPayUCardElementUI", "hy: should not be NULL!!!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/wallet_payu/bind/ui/WalletPayUCardElementUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        walletPayUCardElementUI.f171200e.setEncryptType(50);
        walletPayUCardElementUI.getInput().putParcelable("key_card_element", netScenePayUElementQuery$PayUBankcardElement);
        walletPayUCardElementUI.getInput().putString("key_card_id", walletPayUCardElementUI.f171200e.getText());
        walletPayUCardElementUI.getInput().putString("key_cvv", walletPayUCardElementUI.f171202g.getText());
        walletPayUCardElementUI.getInput().putString("key_expire_data", walletPayUCardElementUI.f171201f.getText());
        walletPayUCardElementUI.getNetController().d(new Object[0]);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_payu/bind/ui/WalletPayUCardElementUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
