package com.tencent.mm.plugin.mall.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public class v0 extends MMBaseAccessibilityConfig {
    public v0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        focusOrder().next(R.id.j9l);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.gyc);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.j9l);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).descFormat(R.string.f45776c5).valueByView(R.id.hjn).valueByView(R.id.hhg);
        configHelperRoot.view(R.id.j9m).type(viewType).descFormat(R.string.f45776c5).valueByView(R.id.hjn).valueByView(R.id.hhg);
        configHelperRoot.view(R.id.j9n).type(viewType).descFormat(R.string.f45776c5).valueByView(R.id.hjn).valueByView(R.id.hhg);
        root(R.id.j9s).view(R.id.j9t).type(viewType).desc(new u0(this));
    }
}
