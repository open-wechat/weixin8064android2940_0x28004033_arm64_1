package df4;

import wq4.oi3;

/* loaded from: classes10.dex */
public final class f implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f210960a;

    public f(h hVar) {
        this.f210960a = hVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        oi3 oi3Var = (oi3) fVar.f66523d;
        if (oi3Var == null) {
            return null;
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            return oi3Var;
        }
        this.f210960a.f210974f.postValue(Long.valueOf(oi3Var.f406582d));
        ff4.h.l(oi3Var.f406582d);
        return oi3Var;
    }
}
