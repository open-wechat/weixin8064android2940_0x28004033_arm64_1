package va2;

import java.util.Comparator;
import wq4.th1;

/* loaded from: classes.dex */
public final class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((th1) obj2).getLong(15)), Long.valueOf(((th1) obj).getLong(15)));
    }
}
