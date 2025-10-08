package bg4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import com.tencent.mm.plugin.wallet_ecard.ui.WalletECardBindCardListUI;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class k implements c7 {

    /* renamed from: a */
    public final /* synthetic */ n f15719a;

    public k(n nVar) {
        this.f15719a = nVar;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        n nVar = this.f15719a;
        nVar.f15725c.dismiss();
        MMActivity mMActivity = nVar.f390010a;
        if (mMActivity instanceof WalletECardBindCardListUI) {
            ((WalletECardBindCardListUI) mMActivity).L6();
        }
    }
}
