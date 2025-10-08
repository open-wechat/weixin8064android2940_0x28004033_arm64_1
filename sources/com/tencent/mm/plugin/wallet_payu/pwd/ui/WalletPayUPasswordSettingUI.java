package com.tencent.mm.plugin.wallet_payu.pwd.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.pwd.ui.WalletPasswordSettingUI;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.wallet_core.a;
import pg4.g;
import pg4.j;

/* loaded from: classes10.dex */
public class WalletPayUPasswordSettingUI extends WalletPasswordSettingUI {
    @Override // com.tencent.mm.plugin.wallet.pwd.ui.WalletPasswordSettingUI
    public void O6() {
        a.j(this, g.class, null, null);
    }

    @Override // com.tencent.mm.plugin.wallet.pwd.ui.WalletPasswordSettingUI
    public void Q6() {
        a.j(this, j.class, null, null);
    }

    @Override // com.tencent.mm.plugin.wallet.pwd.ui.WalletPasswordSettingUI
    public int R6() {
        return R.xml.f50494d4;
    }

    @Override // com.tencent.mm.plugin.wallet.pwd.ui.WalletPasswordSettingUI
    public void Z6() {
        ((h0) getPreferenceScreen()).m("wallet_modify_gesture_password", true);
        ((h0) getPreferenceScreen()).m("wallet_open_gesture_password", true);
    }
}
