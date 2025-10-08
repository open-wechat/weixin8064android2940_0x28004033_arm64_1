package rg0;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class p1 extends ma5.c implements o1 {
    public p1() {
        super(f65.d.f226143b);
    }

    @Override // rg0.o1
    public void u() {
        LinkedList linkedList;
        synchronized (this) {
            linkedList = new LinkedList(this.f442006d);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            z55.b bVar = (z55.b) it.next();
            if (bVar != null) {
                ((o1) bVar.f442009e).u();
            }
        }
    }
}
