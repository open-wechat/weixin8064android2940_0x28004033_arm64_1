package q2;

import java.util.Comparator;

/* loaded from: classes12.dex */
public final class k1 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final k1 f332414d = new k1();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        w a16 = (w) obj;
        w b16 = (w) obj2;
        kotlin.jvm.internal.o.g(a16, "a");
        kotlin.jvm.internal.o.g(b16, "b");
        int i16 = kotlin.jvm.internal.o.i(b16.f332489n, a16.f332489n);
        return i16 != 0 ? i16 : kotlin.jvm.internal.o.i(a16.hashCode(), b16.hashCode());
    }
}
