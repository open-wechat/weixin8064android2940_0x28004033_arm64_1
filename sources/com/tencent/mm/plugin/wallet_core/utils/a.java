package com.tencent.mm.plugin.wallet_core.utils;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class a extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterView = root(R.layout.d5l).view(R.id.pc1);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).descFormat(R.string.l0_).valueByView(R.id.pc2);
        root(R.layout.k2).disable(R.id.i3y);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.k1);
        configHelperRoot.view(R.id.cgr).descFormat(R.string.l0_).valueByView(R.id.az6);
        configHelperRoot.disable(R.id.az6);
        configHelperRoot.disable(R.id.az5);
        root(R.layout.bc).view(R.id.jha).type(viewType).desc(R.string.kgi);
    }
}
