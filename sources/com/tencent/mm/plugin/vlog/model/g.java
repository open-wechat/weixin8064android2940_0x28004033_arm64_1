package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f165519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f165520e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n nVar, di5.a aVar) {
        super(0);
        this.f165519d = nVar;
        this.f165520e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.CompositionExporter", "export: canceled", null);
        n nVar = this.f165519d;
        l65.w wVar = nVar.f165623m;
        if (wVar != null) {
            wVar.f296274u = null;
        }
        di5.l lVar = nVar.f165622l;
        if (lVar != null) {
            lVar.invoke(new z(false, true, true, 0, false, false, false, 120, null));
        }
        nVar.f165622l = null;
        di5.a aVar = this.f165520e;
        if (aVar != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
