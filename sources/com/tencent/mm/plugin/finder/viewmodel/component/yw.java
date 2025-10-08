package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes8.dex */
public final class yw implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f128427d;

    public yw(qy qyVar) {
        this.f128427d = qyVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        StringBuilder sb6 = new StringBuilder("search device times:");
        qy qyVar = this.f128427d;
        sb6.append(qyVar.L);
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", sb6.toString(), null);
        int i16 = qyVar.L;
        boolean z16 = false;
        if (i16 >= qyVar.K) {
            qyVar.L = 0;
            qyVar.getClass();
            ah0.v.V(new wx(qyVar));
            return false;
        }
        qyVar.L = i16 + 1;
        String strA = ue.t.a();
        String strB = ue.t.b();
        int i17 = u21.i0.f369134h;
        u21.i0 i0Var = u21.h0.f369130a;
        if (com.tencent.mm.sdk.platformtools.a2.b(strA) && com.tencent.mm.sdk.platformtools.a2.b(strB)) {
            z16 = true;
        }
        i0Var.f(z16);
        return true;
    }
}
