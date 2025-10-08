package fn2;

import java.util.Comparator;
import wq4.ds0;

/* loaded from: classes3.dex */
public final class g0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((ds0) obj2).getLong(2)), Long.valueOf(((ds0) obj).getLong(2)));
    }
}
