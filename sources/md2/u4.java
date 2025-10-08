package md2;

import java.util.Comparator;
import wq4.gl4;

/* loaded from: classes.dex */
public final class u4 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((gl4) obj).getLong(0)), Long.valueOf(((gl4) obj2).getLong(0)));
    }
}
