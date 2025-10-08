package rh5;

import java.util.Comparator;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c implements Comparator {

    /* renamed from: d */
    public static final c f345992d = new c();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Comparable a16 = (Comparable) obj;
        Comparable b16 = (Comparable) obj2;
        o.g(a16, "a");
        o.g(b16, "b");
        return a16.compareTo(b16);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return d.f345993d;
    }
}
