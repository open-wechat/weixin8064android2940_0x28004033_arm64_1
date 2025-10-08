package com.tencent.mm.plugin.wallet.pwd.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes6.dex */
public class b1 extends MMBaseAccessibilityConfig {
    public b1(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.d5y);
        configHelperRoot.disable(R.id.m7j);
        configHelperRoot.disable(R.id.aup);
        configHelperRoot.disable(R.id.auo);
        configHelperRoot.disable(R.id.h83);
        configHelperRoot.disable(R.id.pcd);
        configHelperRoot.disable(R.id.pel);
        configHelperRoot.focusFirst(R.id.pbm);
        configHelperRoot.focusOrder().next(R.id.hdt).next(R.id.pf5).next(R.id.pbn).next(R.id.pcg).next(R.id.he1).next(R.id.tenpay_push_down).next(com.tenpay.R.id.tenpay_keyboard_1).next(com.tenpay.R.id.tenpay_keyboard_2).next(com.tenpay.R.id.tenpay_keyboard_3).next(com.tenpay.R.id.tenpay_keyboard_4).next(com.tenpay.R.id.tenpay_keyboard_5).next(com.tenpay.R.id.tenpay_keyboard_6).next(com.tenpay.R.id.tenpay_keyboard_7).next(com.tenpay.R.id.tenpay_keyboard_8).next(com.tenpay.R.id.tenpay_keyboard_9).next(com.tenpay.R.id.tenpay_keyboard_x).next(com.tenpay.R.id.tenpay_keyboard_0).next(com.tenpay.R.id.tenpay_keyboard_d).next(R.id.actionbar_up_indicator);
        int iB = is4.a.b(getContext(), 24);
        configHelperRoot.view(R.id.pcg).expand(iB, iB, iB, iB);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        super.onResume();
    }
}
