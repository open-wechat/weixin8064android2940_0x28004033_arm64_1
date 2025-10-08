package com.tencent.mm.ui.conversation;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class b8 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterDisableChildren = root(R.layout.a2v).view(R.id.f40573cj0).disableChildren();
        ViewType viewType = ViewType.Button;
        viewSetterDisableChildren.type(viewType).desc(new z7(this));
        root(R.layout.a2w).view(R.id.f40573cj0).disableChildren().type(viewType).desc(new a8(this));
    }
}
