package w2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final y f388618d = new y();

    public y() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        List list = (List) it;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            Object obj = list.get(i16);
            c cVar = (kotlin.jvm.internal.o.b(obj, Boolean.FALSE) || obj == null) ? null : (c) ((s1.a0) f1.f388495c).a(obj);
            kotlin.jvm.internal.o.d(cVar);
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
