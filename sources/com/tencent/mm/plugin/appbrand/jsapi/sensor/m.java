package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.x0;

/* loaded from: classes8.dex */
public class m extends p {

    /* renamed from: m */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78122m;

    /* renamed from: n */
    public final /* synthetic */ m0 f78123n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar2, m0 m0Var) {
        super(lVar);
        this.f78122m = lVar2;
        this.f78123n = m0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        this.f78130d = true;
        x0.e(this.f78122m.getAppId(), this);
        this.f78123n.b(this);
    }
}
