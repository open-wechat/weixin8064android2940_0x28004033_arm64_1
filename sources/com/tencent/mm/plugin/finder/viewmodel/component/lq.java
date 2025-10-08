package com.tencent.mm.plugin.finder.viewmodel.component;

import wq4.y11;

/* loaded from: classes6.dex */
public final class lq implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ nq f127046a;

    public lq(nq nqVar) {
        this.f127046a = nqVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if ((fVar != null && fVar.f66520a == 0) && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            kotlin.jvm.internal.o.f(resp, "resp");
            nq nqVar = this.f127046a;
            nqVar.E3((y11) resp);
            ah0.v.V(new kq(nqVar));
        }
        return oh5.f0.f319900a;
    }
}
