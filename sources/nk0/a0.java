package nk0;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public abstract class a0 {
    public static final String a(CopyOnWriteArraySet copyOnWriteArraySet) {
        kotlin.jvm.internal.o.g(copyOnWriteArraySet, "<this>");
        StringBuilder sb6 = new StringBuilder("[");
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            sb6.append(((Integer) it.next()) + ", ");
        }
        sb6.append("]");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
