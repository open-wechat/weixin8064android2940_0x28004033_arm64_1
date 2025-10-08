package ul;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;

/* loaded from: classes13.dex */
public final class t extends g {

    /* renamed from: f, reason: collision with root package name */
    public final Stack f373974f = new Stack();

    public Object clone() {
        return super.clone();
    }

    public final gf0.n j(boolean z16) {
        e(false).size();
        e(true).size();
        Iterator it = e(z16).iterator();
        while (it.hasNext()) {
            gf0.f fVar = (gf0.f) it.next();
            if (fVar instanceof gf0.n) {
                return (gf0.n) fVar;
            }
        }
        return null;
    }

    public final gf0.o k(boolean z16) {
        e(false).size();
        e(true).size();
        Iterator it = e(z16).iterator();
        while (it.hasNext()) {
            gf0.f fVar = (gf0.f) it.next();
            if (fVar instanceof gf0.o) {
                return (gf0.o) fVar;
            }
        }
        return null;
    }

    public final LinkedList l() {
        LinkedList linkedList = new LinkedList();
        Iterator it = e(true).iterator();
        while (it.hasNext()) {
            gf0.f fVar = (gf0.f) it.next();
            if (fVar instanceof gf0.o) {
                linkedList.add(fVar);
            }
        }
        e(false).size();
        e(true).size();
        linkedList.size();
        return linkedList;
    }
}
