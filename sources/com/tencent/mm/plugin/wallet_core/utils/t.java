package com.tencent.mm.plugin.wallet_core.utils;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class t extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.d9e);
        configHelperRoot.disable(R.id.pqn);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.pqm);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).descFormat(R.string.l0_).valueByView(R.id.pqn);
        configHelperRoot.focusFirst(R.id.pqo);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.d9d);
        configHelperRoot2.disable(R.id.pgh);
        configHelperRoot2.disable(R.id.pgf);
        configHelperRoot2.disable(R.id.pgg);
        configHelperRoot2.disable(R.id.pq9);
        configHelperRoot2.disable(R.id.pq6);
        configHelperRoot2.disable(R.id.pq8);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.id.pqc);
        configHelperRoot3.view(R.id.pqc).type(viewType).descFormat(R.string.klb).valueByView(R.id.pf5).valueByView(R.id.pbn);
        configHelperRoot3.disable(R.id.pf5);
        configHelperRoot3.disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.id.pq_);
        configHelperRoot4.view(R.id.pq_).type(viewType).descFormat(R.string.klb).valueByView(R.id.pf5).valueByView(R.id.pbn);
        configHelperRoot4.disable(R.id.pf5);
        configHelperRoot4.disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot5 = root(R.id.pq7);
        configHelperRoot5.view(R.id.pq7).type(viewType).descFormat(R.string.klb).valueByView(R.id.pf5).valueByView(R.id.pbn);
        configHelperRoot5.disable(R.id.pf5);
        configHelperRoot5.disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot6 = root(R.id.pq5);
        configHelperRoot6.view(R.id.pq5).type(viewType).descFormat(R.string.klb).valueByView(R.id.pf5).valueByView(R.id.pbn);
        configHelperRoot6.disable(R.id.pf5);
        configHelperRoot6.disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot7 = root(R.id.pq4);
        configHelperRoot7.view(R.id.pq4).type(viewType).descFormat(R.string.klb).valueByView(R.id.pf5).valueByView(R.id.pbn);
        configHelperRoot7.disable(R.id.pf5);
        configHelperRoot7.disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot8 = root(R.id.pq3);
        configHelperRoot8.view(R.id.pq3).type(viewType).descFormat(R.string.klb).valueByView(R.id.pf5).valueByView(R.id.pbn);
        configHelperRoot8.disable(R.id.pf5);
        configHelperRoot8.disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot9 = root(R.id.pq2);
        configHelperRoot9.view(R.id.pq2).type(viewType).descFormat(R.string.klb).valueByView(R.id.pf5).valueByView(R.id.pbn);
        configHelperRoot9.disable(R.id.pf5);
        configHelperRoot9.disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot10 = root(R.id.pqb);
        configHelperRoot10.view(R.id.pqb).type(viewType).descFormat(R.string.klb).valueByView(R.id.pf5).valueByView(R.id.pbn);
        configHelperRoot10.disable(R.id.pf5);
        configHelperRoot10.disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot11 = root(R.id.pq1);
        configHelperRoot11.view(R.id.pq1).type(viewType).descFormat(R.string.klb).valueByView(R.id.pf5).valueByView(R.id.pbn);
        configHelperRoot11.disable(R.id.pf5);
        configHelperRoot11.disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot12 = root(R.layout.d9_);
        configHelperRoot12.focusFirst(R.id.ppq);
        configHelperRoot12.disable(R.id.ppp);
        configHelperRoot12.disable(R.id.ppn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot13 = root(R.id.ppr);
        configHelperRoot13.view(R.id.ppr).type(viewType).descFormat(R.string.klb).valueByView(R.id.pf5).valueByView(R.id.pbn);
        configHelperRoot13.disable(R.id.pf5);
        configHelperRoot13.disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot14 = root(R.layout.d9c);
        configHelperRoot14.focusFirst(R.id.pgi);
        configHelperRoot14.disable(R.id.pge);
        configHelperRoot14.disable(R.id.pgj);
        configHelperRoot14.disable(R.id.pq0);
        root(R.id.ppy).disable(R.id.pf5);
        root(R.layout.d8c).focusFirst(R.id.pes);
    }
}
