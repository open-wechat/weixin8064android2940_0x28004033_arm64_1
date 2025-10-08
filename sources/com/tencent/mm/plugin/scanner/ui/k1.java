package com.tencent.mm.plugin.scanner.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class k1 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.chp);
        configHelperRoot.disable(R.id.ad6);
        configHelperRoot.disable(R.id.ad8);
        configHelperRoot.focusFirst(R.id.avx);
        configHelperRoot.view(R.id.ofg).descFormat(R.string.jpm).valueByView(R.id.ad8).valueByString(R.string.i8u).type(ViewType.Button).clickAs(R.id.ad6);
    }
}
