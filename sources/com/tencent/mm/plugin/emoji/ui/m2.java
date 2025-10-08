package com.tencent.mm.plugin.emoji.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class m2 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.a3e).view(R.id.sqj).clickAs(R.id.cot);
        root(R.layout.a3e).view(R.id.sqg).clickAs(R.id.sqh);
        root(R.layout.a3e).view(R.id.tcj).type(ViewType.Button);
    }
}
