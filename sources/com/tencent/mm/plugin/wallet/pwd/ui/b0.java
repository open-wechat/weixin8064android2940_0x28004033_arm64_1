package com.tencent.mm.plugin.wallet.pwd.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public class b0 extends MMBaseAccessibilityConfig {
    public b0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.d6d);
        configHelperRoot.disable(R.id.mc_);
        configHelperRoot.disable(R.id.bed);
        configHelperRoot.disable(R.id.be8);
        configHelperRoot.disable(R.id.be9);
        configHelperRoot.disable(R.id.be_);
        configHelperRoot.disable(R.id.bea);
        configHelperRoot.disable(R.id.f41798he3);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.d5v);
        configHelperRoot2.disable(R.id.pbl);
        configHelperRoot2.disable(R.id.beb);
        configHelperRoot2.disable(R.id.f40284be3);
        configHelperRoot2.disable(R.id.aun);
        configHelperRoot2.view(R.id.bec).type(ViewType.TextView).desc(new a0(this));
        configHelperRoot2.view(R.id.cs5).type(ViewType.Button);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        super.onResume();
    }
}
