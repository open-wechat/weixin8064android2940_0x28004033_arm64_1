package com.tencent.mm.plugin.remittance.mobile.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public class y0 extends MMBaseAccessibilityConfig {
    public y0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.joh).disable(R.id.joh);
        focusFirst(R.id.jol);
    }
}
