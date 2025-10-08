package com.tencent.mm.plugin.card.ui.v3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class f1 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterDesc = root(R.layout.f44426q7).view(R.id.bwa).desc(R.id.bwb);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44427q8);
        configHelperRoot.view(R.id.f40404bw4).desc(e1.f89934d).type(viewType);
        configHelperRoot.disable(R.id.bvq);
    }
}
