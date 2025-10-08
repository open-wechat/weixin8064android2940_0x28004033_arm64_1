package com.tencent.mm.plugin.finder.feed;

import wq4.tf3;

/* loaded from: classes2.dex */
public final class o10 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ q10 f102748a;

    public o10(q10 q10Var) {
        this.f102748a = q10Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        q10 q10Var = this.f102748a;
        q10Var.f102924e.d();
        System.currentTimeMillis();
        int i16 = fVar.f66520a;
        ((tf3) fVar.f66523d).f410730e.size();
        q10Var.f102923d = null;
        q10Var.f102922c = false;
        ((i7) q10Var.f102920a).b(fVar.f66520a, fVar.f66521b, fVar.f66522c, q10Var.f102921b, ((tf3) fVar.f66523d).f410730e);
        return oh5.f0.f319900a;
    }
}
