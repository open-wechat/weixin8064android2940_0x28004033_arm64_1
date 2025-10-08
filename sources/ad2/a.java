package ad2;

import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;
import wq4.a22;

/* loaded from: classes3.dex */
public final class a {
    public a(i iVar) {
    }

    public final c a(a22 a22Var) {
        c cVar = new c();
        if (a22Var != null) {
            ArrayList arrayList = new ArrayList();
            int i16 = 0;
            LinkedList list = a22Var.getList(0);
            o.f(list, "getWording_list(...)");
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                d dVar = new d();
                dVar.f2526a = (String) obj;
                LinkedList list2 = a22Var.getList(3);
                o.f(list2, "getWording_type_list(...)");
                Integer num = (Integer) n0.Y(list2, i16);
                dVar.f2527b = 1;
                if (num != null && num.intValue() > 0) {
                    dVar.f2527b = Integer.valueOf(num.intValue());
                }
                arrayList.add(dVar);
                i16 = i17;
            }
            cVar.f2525a = arrayList;
            a22Var.getInteger(1);
            a22Var.getString(2);
        }
        return cVar;
    }
}
