package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public class s6 extends MMBaseAccessibilityConfig {
    public s6(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.buo).view(R.id.izg).type(ViewType.TextView);
        ViewSetter viewSetterDesc = root(R.layout.buo).view(R.id.f42178j30).desc(R.id.j2y);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        root(R.layout.bup).view(R.id.f42183j35).desc(new r6(this)).type(viewType);
    }
}
