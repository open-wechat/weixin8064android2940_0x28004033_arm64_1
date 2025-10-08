package com.tencent.mm.plugin.setting.ui.setting;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public abstract class i extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public abstract void B3(boolean z16);

    public abstract void C3(boolean z16);

    public abstract String D3(boolean z16);
}
