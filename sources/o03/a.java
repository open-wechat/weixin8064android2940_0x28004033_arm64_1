package o03;

import java.util.Iterator;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a {
    public a(i iVar) {
    }

    public final b a(String webApiName) {
        Object next;
        o.g(webApiName, "webApiName");
        Iterator<E> it = b.f315867h.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (o.b(((b) next).f315869e, webApiName)) {
                break;
            }
        }
        return (b) next;
    }
}
