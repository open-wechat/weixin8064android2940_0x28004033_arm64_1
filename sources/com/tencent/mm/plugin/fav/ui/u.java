package com.tencent.mm.plugin.fav.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public final class u extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.dvc).view(R.id.f40901du4).desc(R.string.c9b);
        root(R.id.dvt).view(R.id.f40901du4).desc(R.string.c9c);
        view(R.id.dwv, R.id.dwv).disable();
    }
}
