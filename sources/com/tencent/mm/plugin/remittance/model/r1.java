package com.tencent.mm.plugin.remittance.model;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class r1 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.ced);
        configHelperRoot.disable(R.id.root_view);
        configHelperRoot.disable(R.id.auq);
        configHelperRoot.disable(R.id.lwn);
        configHelperRoot.disable(R.id.lv5);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.d85);
        configHelperRoot2.view(R.id.pbn).type(ViewType.TextView).descFormat(R.string.l0b).valueByView(R.id.pf5).valueByView(R.id.pbn).valueByString(R.string.i06);
        configHelperRoot2.disable(R.id.pf5);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.layout.d96);
        ViewSetter viewSetterView = configHelperRoot3.view(R.id.keyboard_action);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType);
        configHelperRoot3.view(R.id.keyboard_animation_action).type(viewType).descFormat(R.string.l0_).valueByKey("keyboard_title_key");
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.layout.cee);
        configHelperRoot4.view(R.id.lws).descFormat(R.string.hz7).valueByKey("desc_length_key").valueByKey("desc_max_length_key");
        configHelperRoot4.view(R.id.lws).talkOn(q1.f147674d);
        configHelperRoot4.view(R.id.lwq).type(viewType).desc(R.string.hz6);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot5 = root(R.layout.cec);
        configHelperRoot5.view(R.id.gw7).type(viewType).desc(R.string.b9a);
        configHelperRoot5.focusFirst(R.id.gwd);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot6 = root(R.layout.ce5);
        configHelperRoot6.view(R.id.lx7).descFormat(R.string.klb).valueByView(R.id.lvw).valueByView(R.id.lvk);
        configHelperRoot6.view(R.id.kao).descFormat(R.string.l0b).valueByView(R.id.lwl).valueByView(R.id.lwm).valueByView(R.id.kao);
        configHelperRoot6.disable(R.id.root_view);
        configHelperRoot6.disable(R.id.lvw);
        configHelperRoot6.disable(R.id.lvk);
        configHelperRoot6.disable(R.id.lwl);
        configHelperRoot6.disable(R.id.lwm);
        configHelperRoot6.focusFirst(R.id.lx7);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot7 = root(R.layout.ce3);
        configHelperRoot7.view(R.id.lvf).descFormat(R.string.kla).valueByView(R.id.lvj).valueByView(R.id.lvf);
        configHelperRoot7.disable(R.id.lvj);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot8 = root(R.layout.ce1);
        configHelperRoot8.disable(R.id.lut);
        configHelperRoot8.disable(R.id.lv0);
        configHelperRoot8.disable(R.id.lx_);
        configHelperRoot8.disable(R.id.lxa);
        configHelperRoot8.disable(R.id.lxb);
        configHelperRoot8.disable(R.id.root_view);
        configHelperRoot8.disable(R.id.luy);
        configHelperRoot8.disable(R.id.lux);
        configHelperRoot8.disable(R.id.luo);
        configHelperRoot8.focusFirst(R.id.pbn);
        configHelperRoot8.view(R.id.lx9).type(viewType).descFormat(R.string.l0_).valueByView(R.id.lxb);
        configHelperRoot8.view(R.id.lup).descFormat(R.string.klb).valueByView(R.id.luo).valueByView(R.id.lup);
        configHelperRoot8.view(R.id.e53).descFormat(R.string.klb).valueByView(R.id.e51).valueByView(R.id.e52);
    }
}
