package xf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardLuckyMoneyDialog;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class s1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletSuccPageAwardLuckyMoneyDialog f423175d;

    public s1(WalletSuccPageAwardLuckyMoneyDialog walletSuccPageAwardLuckyMoneyDialog) {
        this.f423175d = walletSuccPageAwardLuckyMoneyDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardLuckyMoneyDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f423175d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardLuckyMoneyDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
