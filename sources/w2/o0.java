package w2;

import java.util.List;

/* loaded from: classes12.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final o0 f388585d = new o0();

    public o0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        List list = (List) it;
        Object obj = list.get(0);
        h3.f fVar = obj != null ? (h3.f) obj : null;
        Object obj2 = list.get(1);
        h3.h hVar = obj2 != null ? (h3.h) obj2 : null;
        Object obj3 = list.get(2);
        i3.v[] vVarArr = i3.t.f266516b;
        s1.x xVar = f1.f388507o;
        Boolean bool = Boolean.FALSE;
        i3.t tVar = (kotlin.jvm.internal.o.b(obj3, bool) || obj3 == null) ? null : (i3.t) ((s1.a0) xVar).a(obj3);
        kotlin.jvm.internal.o.d(tVar);
        long j16 = tVar.f266518a;
        Object obj4 = list.get(3);
        h3.n nVar = h3.n.f258628c;
        return new p(fVar, hVar, j16, (kotlin.jvm.internal.o.b(obj4, bool) || obj4 == null) ? null : (h3.n) ((s1.a0) f1.f388501i).a(obj4), null, null, null);
    }
}
