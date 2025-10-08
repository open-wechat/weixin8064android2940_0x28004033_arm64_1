package com.tencent.mm.plugin.offline;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.autogen.events.OfflineBindCardEventEvent;
import com.tencent.mm.plugin.offline.ui.WalletOfflineEntranceUI;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.WalletPwdConfirmUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletVerifyCodeUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class i extends hf4.j {
    public static void H(i iVar, MMActivity mMActivity) {
        iVar.getClass();
        WalletBaseUI walletBaseUI = (WalletBaseUI) mMActivity;
        String string = walletBaseUI.getInput().getString("key_pwd1");
        int i16 = walletBaseUI.getInput().getInt("offline_add_fee", 0);
        Bankcard bankcardD = pd3.l.d(true);
        if (bankcardD != null) {
            walletBaseUI.doSceneForceProgress(new nd3.k(bankcardD, string, i16));
        }
    }

    @Override // hf4.j, hf4.b, com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        return super.A(activity, bundle);
    }

    @Override // hf4.j, com.tencent.mm.wallet_core.h
    public String e() {
        return "OfflineBindCardProcess";
    }

    @Override // hf4.j, com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        new OfflineBindCardEventEvent().e();
        if (pd3.l.k()) {
            h(activity, WalletOfflineEntranceUI.class, -1, null, true);
        } else if (bundle.getInt("key_entry_scene", -1) == 2) {
            j(activity, "offline", "ui.WalletOfflineEntranceUI");
        } else {
            j(activity, "mall", ".ui.MallIndexUIv2");
        }
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // hf4.j, hf4.b, com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
        super.o(activity, i16, bundle);
    }

    @Override // hf4.j, com.tencent.mm.wallet_core.h
    public w95.g p(MMActivity mMActivity, w95.b0 b0Var) {
        return mMActivity instanceof WalletVerifyCodeUI ? new g(this, mMActivity, b0Var) : mMActivity instanceof WalletPwdConfirmUI ? new h(this, mMActivity, b0Var) : super.p(mMActivity, b0Var);
    }

    @Override // hf4.j, hf4.b, com.tencent.mm.wallet_core.h
    public boolean t(Activity activity, Bundle bundle) {
        return super.t(activity, bundle);
    }
}
