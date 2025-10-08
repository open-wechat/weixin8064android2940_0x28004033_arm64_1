package vh3;

import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b {
    public b(i iVar) {
    }

    public final int a(int i16, List list, List list2) {
        int size;
        int size2;
        if (-1 != i16) {
            return i16;
        }
        if (list == null || list.isEmpty()) {
            size = 0;
        } else {
            o.d(list);
            size = list.size();
        }
        if (list2 == null || list2.isEmpty()) {
            size2 = 0;
        } else {
            o.d(list2);
            size2 = list2.size();
        }
        if (size <= 2 && size2 == 0) {
            return 1;
        }
        if (size > 2 && size2 == 0) {
            return 3;
        }
        if ((size <= 0 || size2 <= 0) && size2 <= 1 && size <= 1) {
            return (size == 0 && size2 == 1) ? 2 : 0;
        }
        return 4;
    }
}
