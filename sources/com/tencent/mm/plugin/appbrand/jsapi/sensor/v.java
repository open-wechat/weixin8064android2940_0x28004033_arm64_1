package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.x0;

/* loaded from: classes8.dex */
public class v extends y {

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78143g;

    /* renamed from: h */
    public final /* synthetic */ m0 f78144h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar2, m0 m0Var) {
        super(lVar);
        this.f78143g = lVar2;
        this.f78144h = m0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        this.f78147d = true;
        x0.e(this.f78143g.getAppId(), this);
        this.f78144h.b(this);
    }
}
