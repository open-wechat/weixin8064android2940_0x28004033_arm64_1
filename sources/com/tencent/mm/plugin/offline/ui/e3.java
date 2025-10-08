package com.tencent.mm.plugin.offline.ui;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public class e3 extends MMBaseAccessibilityConfig {
    public e3(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    public void B3() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.khc);
        ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.pev);
        if (viewGroup == null || viewGroup2 == null) {
            return;
        }
        if (viewGroup.isShown()) {
            viewGroup.setImportantForAccessibility(1);
            viewGroup2.setImportantForAccessibility(4);
        } else {
            viewGroup.setImportantForAccessibility(2);
            viewGroup2.setImportantForAccessibility(1);
        }
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.khh);
        configHelperRoot.disable(R.id.khe);
        focusFirst(R.id.pcu);
        focusOrder().next(R.id.pcu);
        configHelperRoot.view(R.id.pav).desc(R.string.l1_).clickAs(R.id.paw);
        configHelperRoot.view(R.id.peu).type(ViewType.TextView);
        configHelperRoot.view(R.id.khm).desc(R.string.heb);
        configHelperRoot.view(R.id.o_f).desc(R.string.kro);
        configHelperRoot.view(R.id.kct).desc(R.string.krs);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.nxl);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType);
        configHelperRoot.view(R.id.ofx).desc(new c3(this));
        configHelperRoot.view(R.id.pcw).desc(R.string.hdw).type(viewType);
        configHelperRoot.view(R.id.f43793pd4).desc(R.string.f48553hp3).type(viewType);
        configHelperRoot.view(R.id.pcs).desc(R.string.gat).type(viewType);
        configHelperRoot.view(R.id.pcx).desc(R.string.f48258gl3).type(viewType);
        configHelperRoot.view(R.id.pct).desc(R.string.ado).type(viewType);
        configHelperRoot.view(R.id.pf7).desc(new d3(this)).type(viewType);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        super.onResume();
        B3();
    }
}
