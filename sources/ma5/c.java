package ma5;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public abstract class c extends z55.a {
    public c() {
        super(new f());
    }

    public z55.b x(Object obj) {
        z55.b bVar = new z55.b(obj, this);
        synchronized (this) {
            this.f442006d.add(bVar);
        }
        return bVar;
    }

    public void y(b bVar) {
        LinkedList linkedList;
        if (bVar == null) {
            return;
        }
        synchronized (this) {
            linkedList = new LinkedList(this.f442006d);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            z55.b bVar2 = (z55.b) it.next();
            if (bVar2 != null) {
                bVar.a(bVar2.f442009e);
            }
        }
    }
}
