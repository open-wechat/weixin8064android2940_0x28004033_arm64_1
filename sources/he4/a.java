package he4;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.wallet_core.model.i1;
import hf4.j;

/* loaded from: classes10.dex */
public class a extends j {
    @Override // hf4.j, hf4.b, com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        i1.b(14);
        return super.A(activity, bundle);
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public void c(Activity activity, int i16) {
        i1.a();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // hf4.j, com.tencent.mm.wallet_core.h
    public String e() {
        return "BalanceFetchCardProcess";
    }

    @Override // hf4.j, com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        i1.a();
        if (bundle == null || !bundle.getBoolean("intent_bind_end", false)) {
            activity.finish();
            return;
        }
        Intent intent = new Intent();
        intent.putExtras(bundle);
        if (bundle.getInt("from_bind_ui", 2) == 1) {
            intent.putExtra("from_bind_ui", 1);
            k(activity, "wallet", ".balance.ui.WalletBalanceManagerUI", -1, intent, true);
        } else {
            intent.putExtra("from_bind_ui", 2);
            k(activity, "wallet", ".balance.ui.WalletBalanceFetchUI", -1, intent, true);
        }
    }
}
