package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class e extends hf4.j {
    @Override // hf4.j, hf4.b, com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        return super.A(activity, bundle);
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public void c(Activity activity, int i16) {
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
        if (bundle == null || !bundle.getBoolean("intent_bind_end", false)) {
            activity.finish();
        } else {
            k(activity, "wallet", ".balance.ui.lqt.WalletLqtSaveFetchUI", -1, new Intent(), true);
        }
    }
}
