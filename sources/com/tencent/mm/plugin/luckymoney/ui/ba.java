package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class ba extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.j5i);
        configHelperRoot.disable(R.id.j5b);
        configHelperRoot.disable(R.id.j6v);
        configHelperRoot.disable(R.id.j6w);
        configHelperRoot.disable(R.id.j2e);
        ViewSetter viewSetterDesc = configHelperRoot.view(R.id.j2j).desc(R.id.j2k);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        view(R.id.j1d, R.id.j1d).desc(y9.f139055d);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.j7e);
        configHelperRoot2.view(R.id.j6y).disable();
        configHelperRoot2.view(R.id.j0p).desc(R.string.gj7).type(viewType);
        configHelperRoot.view(R.id.j1g).desc(z9.f139091d).type(viewType);
        configHelperRoot.view(R.id.f42168j13).desc(aa.f138039d).type(viewType);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        super.onResume();
    }
}
