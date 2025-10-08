package ph5;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class p1 extends o1 {
    public static final HashSet b(Object... elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        HashSet hashSet = new HashSet(b1.c(elements.length));
        z.p0(elements, hashSet);
        return hashSet;
    }

    public static final Set c(Object... elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(b1.c(elements.length));
        z.p0(elements, linkedHashSet);
        return linkedHashSet;
    }

    public static final Set d(Object... elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return z.y0(elements);
    }
}
