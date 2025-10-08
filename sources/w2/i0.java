package w2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final i0 f388539d = new i0();

    public i0() {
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
            d3.b bVar = (kotlin.jvm.internal.o.b(obj, Boolean.FALSE) || obj == null) ? null : (d3.b) ((s1.a0) f1.f388510r).a(obj);
            kotlin.jvm.internal.o.d(bVar);
            arrayList.add(bVar);
        }
        return new d3.d(arrayList);
    }
}
