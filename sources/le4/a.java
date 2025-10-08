package le4;

import android.app.Activity;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.wallet.loan.WalletLoanCheckPwdUI;
import com.tencent.mm.plugin.wallet.pay.ui.WalletLoanRepaymentUI;
import com.tencent.mm.wallet_core.h;
import hf4.j;
import pb0.a3;

/* loaded from: classes10.dex */
public class a extends j {
    @Override // hf4.j, hf4.b, com.tencent.mm.wallet_core.h
    public h A(Activity activity, Bundle bundle) {
        if (((a3) n0.c(a3.class)).Ma().w()) {
            B(activity, WalletLoanCheckPwdUI.class, bundle);
        } else {
            super.A(activity, bundle);
        }
        return this;
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public void c(Activity activity, int i16) {
        f(activity, this.f200444c);
    }

    @Override // hf4.j, com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        h(activity, WalletLoanRepaymentUI.class, bundle.getBoolean("intent_bind_end", false) ? -1 : 0, null, true);
    }
}
