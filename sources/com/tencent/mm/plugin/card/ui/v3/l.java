package com.tencent.mm.plugin.card.ui.v3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class l extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterDesc = root(R.layout.f44422q3).view(R.id.bv8).desc(R.id.bv6);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44424q5);
        configHelperRoot.view(R.id.bvw).desc(k.f89957d).type(viewType);
        configHelperRoot.disable(R.id.bvq);
    }
}
