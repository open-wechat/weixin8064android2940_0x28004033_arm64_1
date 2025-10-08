package com.tencent.mm.plugin.remittance.mobile.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public class d2 extends MMBaseAccessibilityConfig {
    public d2(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.joa);
        configHelperRoot.disable(R.id.joa);
        configHelperRoot.disable(R.id.jnm);
        configHelperRoot.view(R.id.jnr).desc(new c2(this));
        ViewSetter viewSetterExpand = configHelperRoot.view(R.id.joc).expand(12, 12, 12, 12);
        ViewType viewType = ViewType.Button;
        viewSetterExpand.type(viewType);
        configHelperRoot.view(R.id.f42905lv4).type(viewType);
        configHelperRoot.view(R.id.f39450lu).type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.f45619d85);
        configHelperRoot2.view(R.id.pbn).type(ViewType.TextView).descFormat(R.string.i1i).valueByView(R.id.f43810pf5).valueByView(R.id.pbn).valueByString(R.string.i06);
        configHelperRoot2.disable(R.id.f43810pf5);
    }
}
