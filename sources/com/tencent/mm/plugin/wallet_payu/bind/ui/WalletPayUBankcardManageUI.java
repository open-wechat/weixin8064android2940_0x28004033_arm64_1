package com.tencent.mm.plugin.wallet_payu.bind.ui;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI;
import com.tencent.mm.plugin.wallet.bind.ui.c;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import ig4.f;
import ig4.h;
import tw4.a;

@a(3)
/* loaded from: classes10.dex */
public class WalletPayUBankcardManageUI extends WalletBankcardManageUI {
    @Override // com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI
    public void L6(Bundle bundle) {
        com.tencent.mm.wallet_core.a.j(this, f.class, bundle, null);
    }

    @Override // com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI
    public void M6(boolean z16) {
        if (z16) {
            doSceneProgress(new lf4.a(), false);
        } else {
            doSceneForceProgress(new lf4.a());
        }
    }

    @Override // com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI
    public c N6() {
        return new jg4.a(this, this.f168531e);
    }

    @Override // com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI
    public void P6(Bankcard bankcard) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_bankcard", bankcard);
        com.tencent.mm.wallet_core.a.j(this, h.class, bundle, null);
    }

    @Override // com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof lf4.a)) {
            return false;
        }
        setContentViewVisibility(0);
        this.f168533g.i(this.f168531e, this.f168532f);
        R6();
        Q6();
        return true;
    }
}
