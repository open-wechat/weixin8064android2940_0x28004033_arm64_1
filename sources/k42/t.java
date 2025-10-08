package k42;

import java.util.Comparator;
import wq4.nl4;

/* loaded from: classes2.dex */
public final class t implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((nl4) obj2).getLong(3)), Long.valueOf(((nl4) obj).getLong(3)));
    }
}
