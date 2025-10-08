package w2;

import java.util.List;

/* loaded from: classes12.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final q0 f388599d = new q0();

    public q0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        List list = (List) it;
        Object obj = list.get(0);
        int i16 = a2.y.f778k;
        s1.x xVar = f1.f388506n;
        Boolean bool = Boolean.FALSE;
        a2.y yVar = (kotlin.jvm.internal.o.b(obj, bool) || obj == null) ? null : (a2.y) ((s1.a0) xVar).a(obj);
        kotlin.jvm.internal.o.d(yVar);
        long j16 = yVar.f779a;
        Object obj2 = list.get(1);
        int i17 = z1.e.f441010e;
        z1.e eVar = (kotlin.jvm.internal.o.b(obj2, bool) || obj2 == null) ? null : (z1.e) ((s1.a0) f1.f388508p).a(obj2);
        kotlin.jvm.internal.o.d(eVar);
        long j17 = eVar.f441011a;
        Object obj3 = list.get(2);
        Float f16 = obj3 != null ? (Float) obj3 : null;
        kotlin.jvm.internal.o.d(f16);
        return new a2.z0(j16, j17, f16.floatValue(), null);
    }
}
