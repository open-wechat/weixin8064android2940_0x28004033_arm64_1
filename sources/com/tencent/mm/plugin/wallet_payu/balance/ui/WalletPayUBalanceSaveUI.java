package com.tencent.mm.plugin.wallet_payu.balance.ui;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceSaveUI;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.x8;
import hg4.a;
import mq4.z;

/* loaded from: classes10.dex */
public class WalletPayUBalanceSaveUI extends WalletBalanceSaveUI {
    @Override // com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceSaveUI
    public void L6() {
        doSceneProgress(new a(this.f167803e, "ZAR"));
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceSaveUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        this.f167808m.setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceSaveUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0 && (n1Var instanceof a)) {
            String str2 = ((a) n1Var).f261516d;
            if (!x8.K0(str2)) {
                PayInfo payInfo = new PayInfo();
                payInfo.f181654m = str2;
                payInfo.f181656o = "";
                payInfo.f181657p = null;
                payInfo.f181649e = 11;
                payInfo.f181661t = null;
                payInfo.f181651g = 0;
                z.e(this, payInfo, 1);
            }
        }
        return false;
    }
}
