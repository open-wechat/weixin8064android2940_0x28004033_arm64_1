package ge2;

import java.util.Iterator;
import java.util.LinkedList;
import ph5.n0;
import wq4.e70;
import wq4.ij1;
import wq4.jo1;

/* loaded from: classes.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final jo1 a(d dVar) {
        kotlin.jvm.internal.o.g(dVar, "<this>");
        ij1 ij1Var = dVar.f237730d;
        e70 e70Var = dVar.f237731e;
        if (e70Var == null) {
            LinkedList list = ij1Var.getList(4);
            kotlin.jvm.internal.o.f(list, "getGifts(...)");
            return (jo1) n0.X(list);
        }
        LinkedList list2 = ij1Var.getList(4);
        Object obj = null;
        if (list2 == null) {
            return null;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.o.b(((jo1) next).getString(0), e70Var.getString(1))) {
                obj = next;
                break;
            }
        }
        return (jo1) obj;
    }
}
