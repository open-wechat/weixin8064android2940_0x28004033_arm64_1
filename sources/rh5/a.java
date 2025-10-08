package rh5;

import di5.l;
import java.util.Comparator;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public abstract class a {
    public static final Comparator a(final l... selectors) {
        o.g(selectors, "selectors");
        if (selectors.length > 0) {
            return new Comparator() { // from class: rh5.a$$a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    for (l lVar : selectors) {
                        int iB = a.b((Comparable) lVar.invoke(obj), (Comparable) lVar.invoke(obj2));
                        if (iB != 0) {
                            return iB;
                        }
                    }
                    return 0;
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final int b(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }
}
