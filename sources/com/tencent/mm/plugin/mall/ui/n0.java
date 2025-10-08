package com.tencent.mm.plugin.mall.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public class n0 extends MMBaseAccessibilityConfig {
    public n0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        focusOrder().next(R.id.khd);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.gyc);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.khd);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).descFormat(R.string.f45775c4).valueByView(R.id.kho);
        configHelperRoot.view(R.id.acb).type(viewType).descFormat(R.string.f45776c5).valueByView(R.id.acw).valueByView(R.id.aco);
        configHelperRoot.view(R.id.adv).type(viewType).descFormat(R.string.f45775c4).valueByView(R.id.aew);
        root(R.id.j9s).view(R.id.j9t).type(viewType).desc(new m0(this));
    }
}
