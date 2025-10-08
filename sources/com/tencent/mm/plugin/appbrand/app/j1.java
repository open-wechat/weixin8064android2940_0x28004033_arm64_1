package com.tencent.mm.plugin.appbrand.app;

import android.view.View;
import com.tencent.mm.accessibility.core.area.ViewTouchAreaExpander;

@cv4.b
/* loaded from: classes6.dex */
public final class j1 extends bv4.w implements qd1.f {
    @Override // qd1.f
    public void dh(View view, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(view, "view");
        ViewTouchAreaExpander.INSTANCE.expand(view, i16, i17, i18, i19);
    }
}
