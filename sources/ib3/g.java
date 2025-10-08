package ib3;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class g implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((Number) obj).longValue()), Long.valueOf(((Number) obj2).longValue()));
    }
}
