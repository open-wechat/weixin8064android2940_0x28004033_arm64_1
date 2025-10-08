package qb2;

import wq4.ao1;

/* loaded from: classes3.dex */
public final class c2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f334217a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f334218b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e4 f334219c;

    public c2(di5.l lVar, String str, e4 e4Var) {
        this.f334217a = lVar;
        this.f334218b = str;
        this.f334219c = e4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        di5.l lVar = this.f334217a;
        if (i16 == 0 && fVar.f66521b == 0) {
            uk2.i3 i3Var = uk2.i3.f373753a;
            tb2.e eVar = this.f334219c.f334291b;
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            kotlin.jvm.internal.o.f(resp, "resp");
            if (i3Var.x(this.f334218b, eVar, (ao1) resp)) {
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                    return f0Var;
                }
            } else if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
                return f0Var;
            }
        } else if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
            return f0Var;
        }
        return null;
    }
}
