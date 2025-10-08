package lm4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxcredit.ui.WalletBindDepositUI;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes10.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBindDepositUI f298770d;

    public b(WalletBindDepositUI walletBindDepositUI) {
        this.f298770d = walletBindDepositUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletBindDepositUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletBindDepositUI walletBindDepositUI = this.f298770d;
        boolean z16 = false;
        if (!walletBindDepositUI.f178299e.n()) {
            u7.makeText(walletBindDepositUI, R.string.ki3, 0).show();
        } else if (!walletBindDepositUI.f178301g.n()) {
            u7.makeText(walletBindDepositUI, R.string.kh_, 0).show();
        } else if (walletBindDepositUI.f178300f.n()) {
            z16 = true;
        } else {
            u7.makeText(walletBindDepositUI, R.string.kim, 0).show();
        }
        if (z16) {
            walletBindDepositUI.getNetController().d(walletBindDepositUI.f178299e.getText(), walletBindDepositUI.f178304m.f169627s, walletBindDepositUI.f178300f.getText(), walletBindDepositUI.f178304m.f169630v, Boolean.FALSE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletBindDepositUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
