package xk3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes.dex */
public class e1 extends MMBaseAccessibilityConfig {
    public e1(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44285jt);
        configHelperRoot.disable(R.id.root_view);
        configHelperRoot.disable(R.id.m7v);
        configHelperRoot.disable(R.id.adn);
        configHelperRoot.disable(R.id.ayb);
        configHelperRoot.disable(R.id.ayd);
        configHelperRoot.disable(R.id.aye);
        configHelperRoot.disable(R.id.ayf);
        configHelperRoot.disable(R.id.ohm);
        configHelperRoot.disable(R.id.ayj);
        configHelperRoot.view(R.id.f43103mn2).descFormat(R.string.aed).valueByView(R.id.aye).valueByView(R.id.ayf);
        configHelperRoot.view(R.id.ohl).descFormat(R.string.aef).valueByView(R.id.ohm).valueByView(R.id.ayj);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.f45619d85);
        configHelperRoot2.disable(R.id.f43810pf5);
        configHelperRoot2.disable(R.id.pel);
        configHelperRoot2.disable(R.id.pbn);
        configHelperRoot2.focusFirst(R.id.f42345jq3);
        configHelperRoot2.view(R.id.f42345jq3).clickAs(R.id.pbn).type(ViewType.EditText).desc(new d1(this, (TenpaySecureEditText) findViewById(R.id.ayb).findViewById(R.id.pbn)));
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        super.onResume();
    }
}
