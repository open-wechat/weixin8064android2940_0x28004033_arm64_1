package lm4;

import android.view.View;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditOpenUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditOpenUI f298771d;

    public b0(WalletWXCreditOpenUI walletWXCreditOpenUI) {
        this.f298771d = walletWXCreditOpenUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditOpenUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f298771d.next();
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditOpenUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
