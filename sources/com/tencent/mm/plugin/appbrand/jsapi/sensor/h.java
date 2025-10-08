package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.x0;

/* loaded from: classes8.dex */
public class h extends k {

    /* renamed from: n */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78104n;

    /* renamed from: o */
    public final /* synthetic */ m0 f78105o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar2, com.tencent.mm.plugin.appbrand.jsapi.l lVar3, m0 m0Var) {
        super(lVar2);
        this.f78104n = lVar3;
        this.f78105o = m0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        this.f78111d = true;
        x0.e(this.f78104n.getAppId(), this);
        this.f78105o.b(this);
    }
}
