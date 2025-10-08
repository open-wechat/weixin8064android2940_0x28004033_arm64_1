package v62;

import java.util.LinkedList;
import qb2.b9;
import qb2.d9;
import qb2.nc;
import qb2.p9;
import r62.q;
import wq4.g21;

/* loaded from: classes3.dex */
public final class h extends q {
    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        g21 g21Var = respWrapper.f342815a;
        if (g21Var == null) {
            return true;
        }
        LinkedList list = g21Var.getList(24);
        if (list != null) {
            p9 p9Var = nc.f334695h;
            p9Var.getClass();
            p9Var.f334793h.post(new d9(list, p9Var));
        }
        LinkedList list2 = g21Var.getList(23);
        if (list2 == null) {
            return true;
        }
        p9 p9Var2 = nc.f334695h;
        p9Var2.getClass();
        p9Var2.f334793h.post(new b9(list2, p9Var2));
        return true;
    }
}
