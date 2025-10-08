package xd2;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.tf1;
import wq4.th1;

/* loaded from: classes.dex */
public abstract class o {
    public static final boolean a(th1 th1Var) {
        Object next;
        kotlin.jvm.internal.o.g(th1Var, "<this>");
        LinkedList list = th1Var.getList(11);
        kotlin.jvm.internal.o.f(list, "getBadge_infos(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((tf1) next).getInteger(0) == 18) {
                break;
            }
        }
        return next != null;
    }
}
