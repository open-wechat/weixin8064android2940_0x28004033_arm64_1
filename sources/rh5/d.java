package rh5;

import java.util.Comparator;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final d f345993d = new d();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Comparable a16 = (Comparable) obj;
        Comparable b16 = (Comparable) obj2;
        o.g(a16, "a");
        o.g(b16, "b");
        return b16.compareTo(a16);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return c.f345992d;
    }
}
