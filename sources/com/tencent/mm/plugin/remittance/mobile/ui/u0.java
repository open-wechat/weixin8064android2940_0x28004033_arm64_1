package com.tencent.mm.plugin.remittance.mobile.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes3.dex */
public class u0 extends MMBaseAccessibilityConfig {
    public u0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.jo_);
        configHelperRoot.disable(R.id.jo_);
        configHelperRoot.view(R.id.f42335jo2).desc(new t0(this));
        root(R.layout.f44015bk).disable(R.id.actionbar_up_indicator);
    }
}
