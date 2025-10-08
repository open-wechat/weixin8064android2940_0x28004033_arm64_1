package ap;

/* loaded from: classes.dex */
public final class m implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f8395a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f8396b;

    public m(di5.l lVar, di5.l lVar2) {
        this.f8395a = lVar;
        this.f8396b = lVar2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean zB = fVar.b();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zB) {
            di5.l lVar = this.f8395a;
            if (lVar != null) {
                com.tencent.mm.protobuf.f resp = fVar.f66523d;
                kotlin.jvm.internal.o.f(resp, "resp");
                lVar.invoke(resp);
                return f0Var;
            }
        } else {
            di5.l lVar2 = this.f8396b;
            if (lVar2 != null) {
                lVar2.invoke(fVar);
                return f0Var;
            }
        }
        return null;
    }
}
