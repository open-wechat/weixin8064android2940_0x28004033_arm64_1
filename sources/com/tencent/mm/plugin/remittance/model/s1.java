package com.tencent.mm.plugin.remittance.model;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class s1 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.ce8);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.d6e);
        configHelperRoot.view(R.id.pbn).type(ViewType.TextView).descFormat(R.string.kwz).valueByKey("page_title_key").valueByView(R.id.f43810pf5).valueByView(R.id.pbn).valueByString(R.string.i06);
        configHelperRoot.disable(R.id.f43810pf5);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.d96);
        ViewSetter viewSetterView = configHelperRoot2.view(R.id.keyboard_action);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType);
        configHelperRoot2.view(R.id.keyboard_animation_action).type(viewType).descFormat(R.string.l0_).valueByKey("keyboard_title_key");
    }
}
