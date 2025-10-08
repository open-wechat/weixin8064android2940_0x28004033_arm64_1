package w2;

import java.util.List;

/* loaded from: classes12.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final a0 f388463d = new a0();

    public a0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        List list = (List) it;
        Object obj = list.get(0);
        f fVar = obj != null ? (f) obj : null;
        kotlin.jvm.internal.o.d(fVar);
        Object obj2 = list.get(2);
        Integer num = obj2 != null ? (Integer) obj2 : null;
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        Object obj3 = list.get(3);
        Integer num2 = obj3 != null ? (Integer) obj3 : null;
        kotlin.jvm.internal.o.d(num2);
        int iIntValue2 = num2.intValue();
        Object obj4 = list.get(4);
        String str = obj4 != null ? (String) obj4 : null;
        kotlin.jvm.internal.o.d(str);
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            Object obj5 = list.get(1);
            s1.x xVar = f1.f388497e;
            if (!kotlin.jvm.internal.o.b(obj5, Boolean.FALSE) && obj5 != null) {
                obj = (p) ((s1.a0) xVar).a(obj5);
            }
            kotlin.jvm.internal.o.d(obj);
            return new c(obj, iIntValue, iIntValue2, str);
        }
        if (iOrdinal == 1) {
            Object obj6 = list.get(1);
            s1.x xVar2 = f1.f388498f;
            if (!kotlin.jvm.internal.o.b(obj6, Boolean.FALSE) && obj6 != null) {
                obj = (g1) ((s1.a0) xVar2).a(obj6);
            }
            kotlin.jvm.internal.o.d(obj);
            return new c(obj, iIntValue, iIntValue2, str);
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new oh5.j();
            }
            Object obj7 = list.get(1);
            obj = obj7 != null ? (String) obj7 : null;
            kotlin.jvm.internal.o.d(obj);
            return new c(obj, iIntValue, iIntValue2, str);
        }
        Object obj8 = list.get(1);
        s1.x xVar3 = f1.f388496d;
        if (!kotlin.jvm.internal.o.b(obj8, Boolean.FALSE) && obj8 != null) {
            obj = (r1) ((s1.a0) xVar3).a(obj8);
        }
        kotlin.jvm.internal.o.d(obj);
        return new c(obj, iIntValue, iIntValue2, str);
    }
}
