package h53;

import java.util.Comparator;

/* loaded from: classes3.dex */
public final class o implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((d) obj2).getPriority()), Integer.valueOf(((d) obj).getPriority()));
    }
}
