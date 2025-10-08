package og;

import di5.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final List f319435a = new ArrayList();

    public final void a(Object obj) {
        synchronized (this.f319435a) {
            ((ArrayList) this.f319435a).add(obj);
        }
    }

    public final void b() {
        synchronized (this.f319435a) {
            ((ArrayList) this.f319435a).clear();
        }
    }

    public final List c(l block) {
        o.g(block, "block");
        ArrayList arrayList = new ArrayList();
        synchronized (this.f319435a) {
            Iterator it = this.f319435a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(block.invoke(it5.next()));
        }
        return arrayList2;
    }

    public final void d(l block) {
        o.g(block, "block");
        c(new c(block));
    }
}
