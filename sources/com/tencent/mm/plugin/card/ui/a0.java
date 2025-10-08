package com.tencent.mm.plugin.card.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes3.dex */
public class a0 extends MMBaseAccessibilityConfig {
    public a0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    public void B3(boolean z16) {
        root(R.layout.f44442qn).view(R.id.bax).desc(new x(this)).type(z16 ? ViewType.Button : ViewType.TextView).clickAs(R.id.b8x);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterDesc = root(R.id.bdo).view(R.id.b8n).desc(new t(this));
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        root(R.id.bdo).view(R.id.b8i).desc(new u(this)).type(viewType);
        root(R.layout.f44452qx).view(R.id.bbw).desc(new v(this));
        root(R.id.bct).view(R.id.bb8).desc(new w(this)).type(viewType);
    }
}
