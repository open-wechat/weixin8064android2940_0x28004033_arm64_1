package com.tencent.mm.plugin.wallet_payu.balance.ui;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI;
import lf4.a;
import me4.f1;

/* loaded from: classes10.dex */
public class WalletPayUBalanceManagerUI extends WalletBalanceManagerUI {
    @Override // com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI
    public void L6() {
        doSceneProgress(new a(), f1.aa().da().f345170h == null);
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI
    public void N6() {
        startActivity(WalletPayUBalanceSaveUI.class);
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0 && (n1Var instanceof a)) {
            Q6(false);
        }
        return false;
    }
}
