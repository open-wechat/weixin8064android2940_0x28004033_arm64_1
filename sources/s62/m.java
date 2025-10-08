package s62;

import java.util.Comparator;
import qb2.fd;

/* loaded from: classes3.dex */
public final class m implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((fd) obj).l()), Long.valueOf(((fd) obj2).l()));
    }
}
