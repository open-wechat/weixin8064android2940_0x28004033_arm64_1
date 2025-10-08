package qb3;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class m implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((f) obj2).getPriority()), Integer.valueOf(((f) obj).getPriority()));
    }
}
