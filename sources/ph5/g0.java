package ph5;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class g0 extends f0 {
    public static final void s(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static final void t(List list, Comparator comparator) {
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
