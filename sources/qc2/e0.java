package qc2;

import java.util.Comparator;
import wq4.gw3;

/* loaded from: classes.dex */
public final class e0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((gw3) obj).getLong(1)), Long.valueOf(((gw3) obj2).getLong(1)));
    }
}
