package com.tencent.mm.plugin.appbrand.headless;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.za;

/* loaded from: classes8.dex */
public final class o extends com.tencent.mm.plugin.appbrand.page.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(h7 component) {
        super(component);
        kotlin.jvm.internal.o.g(component, "component");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    public za U(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new jd.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, com.tencent.mm.plugin.appbrand.page.w6
    public boolean k(String str, qd qdVar) {
        return true;
    }
}
