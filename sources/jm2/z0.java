package jm2;

import g32.y6;

/* loaded from: classes2.dex */
public final class z0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y6 f281242a;

    public z0(y6 y6Var) {
        this.f281242a = y6Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            this.f281242a.a(true);
        }
        return oh5.f0.f319900a;
    }
}
