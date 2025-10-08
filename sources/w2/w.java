package w2;

import java.util.List;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final w f388614d = new w();

    public w() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        List list = (List) it;
        Object obj = list.get(0);
        List list2 = null;
        String str = obj != null ? (String) obj : null;
        kotlin.jvm.internal.o.d(str);
        Object obj2 = list.get(1);
        s1.x xVar = f1.f388494b;
        Boolean bool = Boolean.FALSE;
        List list3 = (kotlin.jvm.internal.o.b(obj2, bool) || obj2 == null) ? null : (List) ((s1.a0) xVar).a(obj2);
        kotlin.jvm.internal.o.d(list3);
        Object obj3 = list.get(2);
        List list4 = (kotlin.jvm.internal.o.b(obj3, bool) || obj3 == null) ? null : (List) ((s1.a0) xVar).a(obj3);
        kotlin.jvm.internal.o.d(list4);
        Object obj4 = list.get(3);
        if (!kotlin.jvm.internal.o.b(obj4, bool) && obj4 != null) {
            list2 = (List) ((s1.a0) xVar).a(obj4);
        }
        kotlin.jvm.internal.o.d(list2);
        return new d(str, list3, list4, list2);
    }
}
