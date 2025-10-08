package com.tencent.mm.plugin.remittance.mobile.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public class o0 extends MMBaseAccessibilityConfig {
    public o0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.jnx).disable(R.id.jnx);
        focusFirst(R.id.jny);
        root(R.layout.b9).view(R.id.fq).desc(R.string.krj);
    }
}
