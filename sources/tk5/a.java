package tk5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ph5.b0;
import ph5.n0;
import ph5.p0;

/* loaded from: classes14.dex */
public abstract class a {
    public static final void a(Collection collection, Object obj) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        if (obj != null) {
            collection.add(obj);
        }
    }

    public static final List b(ArrayList arrayList) {
        kotlin.jvm.internal.o.g(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return p0.f327427d;
        }
        if (size == 1) {
            return b0.c(n0.V(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
