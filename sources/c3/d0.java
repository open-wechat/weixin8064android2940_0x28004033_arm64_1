package c3;

import java.util.List;
import w2.f1;
import w2.m1;

/* loaded from: classes12.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final d0 f19279d = new d0();

    public d0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        List list = (List) it;
        Object obj = list.get(0);
        s1.x xVar = f1.f388493a;
        Boolean bool = Boolean.FALSE;
        m1 m1Var = null;
        w2.d dVar = (kotlin.jvm.internal.o.b(obj, bool) || obj == null) ? null : (w2.d) ((s1.a0) xVar).a(obj);
        kotlin.jvm.internal.o.d(dVar);
        Object obj2 = list.get(1);
        int i16 = m1.f388579c;
        s1.x xVar2 = f1.f388504l;
        if (!kotlin.jvm.internal.o.b(obj2, bool) && obj2 != null) {
            m1Var = (m1) ((s1.a0) xVar2).a(obj2);
        }
        kotlin.jvm.internal.o.d(m1Var);
        return new e0(dVar, m1Var.f388580a, (m1) null, 4, (kotlin.jvm.internal.i) null);
    }
}
