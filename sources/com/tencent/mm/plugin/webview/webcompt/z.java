package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import fk.t3;

/* loaded from: classes8.dex */
public final class z extends com.tencent.mm.plugin.appbrand.jsruntime.b {
    public z() {
        super(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.b
    public fk.p G0(IJSRuntime$Config iJSRuntime$Config) {
        boolean z16 = fk.x.f230164a;
        return new t3(iJSRuntime$Config);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.b
    public fk.q0 H0(fk.p jsRuntime, int i16) {
        kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
        fk.a aVar = (fk.a) jsRuntime;
        return new fk.q0(aVar, aVar.b(), new fk.d(aVar, i16));
    }
}
