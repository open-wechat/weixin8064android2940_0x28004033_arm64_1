package u00;

import gf5.i4;
import gf5.k4;
import gf5.m4;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public abstract class c {
    public static final i4 a(m4 m4Var) {
        Object next;
        com.tencent.mm.protobuf.g gVarB;
        kotlin.jvm.internal.o.g(m4Var, "<this>");
        LinkedList linkedList = m4Var.A;
        kotlin.jvm.internal.o.f(linkedList, "getShowBoxItems(...)");
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = true;
            if (((k4) next).f241516d != 1) {
                z16 = false;
            }
            if (z16) {
                break;
            }
        }
        k4 k4Var = (k4) next;
        if (k4Var == null || (gVarB = k4Var.b()) == null) {
            return null;
        }
        i4 i4Var = new i4();
        i4Var.parseFrom(gVarB.g());
        return i4Var;
    }
}
