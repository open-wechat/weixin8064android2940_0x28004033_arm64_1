package lm4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxcredit.ui.WalletCheckIdentityUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes10.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCheckIdentityUI f298772d;

    public c(WalletCheckIdentityUI walletCheckIdentityUI) {
        this.f298772d = walletCheckIdentityUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletCheckIdentityUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletCheckIdentityUI walletCheckIdentityUI = this.f298772d;
        String text = walletCheckIdentityUI.f178305e.getText();
        String text2 = walletCheckIdentityUI.f178306f.getText();
        walletCheckIdentityUI.getClass();
        boolean z16 = false;
        if (x8.K0(text)) {
            u7.makeText(walletCheckIdentityUI, R.string.kjv, 0).show();
        } else if (x8.K0(text2) || text2.length() < 4 || (x8.K0(walletCheckIdentityUI.f178307g) && !walletCheckIdentityUI.f178306f.n())) {
            u7.makeText(walletCheckIdentityUI, R.string.kia, 0).show();
        } else {
            z16 = true;
        }
        if (z16) {
            walletCheckIdentityUI.getNetController().d(text, text2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletCheckIdentityUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
