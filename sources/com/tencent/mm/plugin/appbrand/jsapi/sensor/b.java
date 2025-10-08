package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.x0;

/* loaded from: classes8.dex */
public class b extends f {

    /* renamed from: h */
    public final /* synthetic */ m0 f78077h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, m0 m0Var) {
        super(lVar);
        this.f78077h = m0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        this.f78096e = true;
        x0.e(this.f78098g.getAppId(), this);
        this.f78077h.b(this);
    }
}
