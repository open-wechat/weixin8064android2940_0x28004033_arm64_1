package com.tencent.mm.plugin.card.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes3.dex */
public class h4 extends MMBaseAccessibilityConfig {
    public h4(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.f44461r6).view(R.id.f43142mu4).desc(new g4(this)).type(ViewType.Button);
    }
}
