package qh5;

import java.util.Collection;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class f {
    public static final boolean a(Object[] objArr, int i16, int i17, List list) {
        if (i17 != list.size()) {
            return false;
        }
        for (int i18 = 0; i18 < i17; i18++) {
            if (!kotlin.jvm.internal.o.b(objArr[i16 + i18], list.get(i18))) {
                return false;
            }
        }
        return true;
    }

    public static final String b(Object[] objArr, int i16, int i17, Collection collection) {
        StringBuilder sb6 = new StringBuilder((i17 * 3) + 2);
        sb6.append("[");
        for (int i18 = 0; i18 < i17; i18++) {
            if (i18 > 0) {
                sb6.append(", ");
            }
            Object obj = objArr[i16 + i18];
            if (obj == collection) {
                sb6.append("(this Collection)");
            } else {
                sb6.append(obj);
            }
        }
        sb6.append("]");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final Object[] c(int i16) {
        if (i16 >= 0) {
            return new Object[i16];
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }

    public static final void d(Object[] objArr, int i16, int i17) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        while (i16 < i17) {
            objArr[i16] = null;
            i16++;
        }
    }
}
