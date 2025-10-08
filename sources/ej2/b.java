package ej2;

import java.util.Comparator;
import wq4.v72;

/* loaded from: classes2.dex */
public final class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String string = ((v72) obj).getString(0);
        Integer numValueOf = Integer.valueOf(string != null ? string.hashCode() : 0);
        String string2 = ((v72) obj2).getString(0);
        return rh5.a.b(numValueOf, Integer.valueOf(string2 != null ? string2.hashCode() : 0));
    }
}
