package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes7.dex */
public class t1 extends Preference {
    public t1(WalletPasswordSettingUI walletPasswordSettingUI, Context context) {
        super(context);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        if (this.f186182f != null) {
            view.setOnClickListener(new s1(this));
        }
    }
}
