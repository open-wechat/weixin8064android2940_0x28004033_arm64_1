package q2;

import java.util.Comparator;

/* loaded from: classes12.dex */
public final class h implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        w l16 = (w) obj;
        w l26 = (w) obj2;
        kotlin.jvm.internal.o.g(l16, "l1");
        kotlin.jvm.internal.o.g(l26, "l2");
        int i16 = kotlin.jvm.internal.o.i(l16.f332489n, l26.f332489n);
        return i16 != 0 ? i16 : kotlin.jvm.internal.o.i(l16.hashCode(), l26.hashCode());
    }
}
