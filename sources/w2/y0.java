package w2;

import java.util.List;

/* loaded from: classes12.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final y0 f388619d = new y0();

    public y0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        List list = (List) it;
        Object obj = list.get(0);
        i3.v[] vVarArr = i3.t.f266516b;
        s1.x xVar = f1.f388507o;
        Boolean bool = Boolean.FALSE;
        i3.t tVar = null;
        i3.t tVar2 = (kotlin.jvm.internal.o.b(obj, bool) || obj == null) ? null : (i3.t) ((s1.a0) xVar).a(obj);
        kotlin.jvm.internal.o.d(tVar2);
        long j16 = tVar2.f266518a;
        Object obj2 = list.get(1);
        if (!kotlin.jvm.internal.o.b(obj2, bool) && obj2 != null) {
            tVar = (i3.t) ((s1.a0) xVar).a(obj2);
        }
        kotlin.jvm.internal.o.d(tVar);
        return new h3.n(j16, tVar.f266518a, null);
    }
}
