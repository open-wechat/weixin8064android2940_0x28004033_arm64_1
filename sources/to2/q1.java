package to2;

import gf5.m70;
import gf5.n70;
import gf5.o70;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class q1 extends d05.o0 implements np2.i {

    /* renamed from: e, reason: collision with root package name */
    public o70 f366338e;

    public final String A3(String str, String str2) {
        LinkedList linkedList;
        Object next;
        LinkedList linkedList2;
        Object next2;
        o70 o70Var = this.f366338e;
        String str3 = null;
        if (o70Var != null && (linkedList = o70Var.f242937d) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                n70 n70Var = (n70) next;
                if (kotlin.jvm.internal.o.b(str, n70Var.f242686f[1] ? n70Var.f242684d : "")) {
                    break;
                }
            }
            n70 n70Var2 = (n70) next;
            if (n70Var2 != null && (linkedList2 = n70Var2.f242685e) != null) {
                Iterator it5 = linkedList2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                    m70 m70Var = (m70) next2;
                    if (kotlin.jvm.internal.o.b(str2, m70Var.f242243f[1] ? m70Var.f242241d : "")) {
                        break;
                    }
                }
                m70 m70Var2 = (m70) next2;
                if (m70Var2 != null) {
                    str3 = m70Var2.f242243f[2] ? m70Var2.f242242e : "";
                }
            }
        }
        return str3 == null ? "" : str3;
    }
}
