package com.tencent.mm.feature.finder.live;

/* loaded from: classes.dex */
public final class i6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f62909a;

    public i6(di5.l lVar) {
        this.f62909a = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            ah0.v.V(new h6(this.f62909a, fVar));
        }
        return oh5.f0.f319900a;
    }
}
