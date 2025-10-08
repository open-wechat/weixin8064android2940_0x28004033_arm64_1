package jk4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class j0 {
    public static final String a(String query, String parameterName) {
        Object next;
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(parameterName, "parameterName");
        List listA0 = wk5.n0.a0(query, new char[]{'&'}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listA0, 10));
        Iterator it = listA0.iterator();
        while (it.hasNext()) {
            List listA02 = wk5.n0.a0((String) it.next(), new char[]{'='}, false, 0, 6, null);
            String str = (String) ph5.n0.X(listA02);
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = (String) ph5.n0.X(ph5.n0.P(listA02, 1));
            if (str3 != null) {
                str2 = str3;
            }
            arrayList.add(new oh5.l(str, str2));
        }
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            if (kotlin.jvm.internal.o.b(((oh5.l) next).f319907d, parameterName)) {
                break;
            }
        }
        oh5.l lVar = (oh5.l) next;
        if (lVar != null) {
            return (String) lVar.f319908e;
        }
        return null;
    }
}
