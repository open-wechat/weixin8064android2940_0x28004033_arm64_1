package com.tencent.mm.plugin.wallet_core.utils;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public final class v extends MMBaseAccessibilityConfig {

    /* renamed from: d */
    public boolean f170958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.d5z).view(R.id.hdh).expand(12, 12, 12, 12);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        if (this.f170958d) {
            return;
        }
        this.f170958d = true;
        ((TextView) getContext().findViewById(R.id.pen)).sendAccessibilityEvent(128);
    }
}
