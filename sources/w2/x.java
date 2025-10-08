package w2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class x extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final x f388616d = new x();

    public x() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s1.c0 Saver = (s1.c0) obj;
        List it = (List) obj2;
        kotlin.jvm.internal.o.g(Saver, "$this$Saver");
        kotlin.jvm.internal.o.g(it, "it");
        ArrayList arrayList = new ArrayList(it.size());
        int size = it.size();
        for (int i16 = 0; i16 < size; i16++) {
            arrayList.add(f1.a((c) it.get(i16), f1.f388495c, Saver));
        }
        return arrayList;
    }
}
