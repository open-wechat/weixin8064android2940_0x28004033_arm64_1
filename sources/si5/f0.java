package si5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.e2;
import kk5.f2;
import kk5.z0;
import ph5.c1;
import ph5.n0;

/* loaded from: classes14.dex */
public abstract class f0 {
    public static final f2 a(ti5.g from, ti5.g to5) {
        kotlin.jvm.internal.o.g(from, "from");
        kotlin.jvm.internal.o.g(to5, "to");
        from.l().size();
        to5.l().size();
        e2 e2Var = f2.f291152b;
        List listL = from.l();
        kotlin.jvm.internal.o.f(listL, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(((ti5.e2) it.next()).g());
        }
        List listL2 = to5.l();
        kotlin.jvm.internal.o.f(listL2, "getDeclaredTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(listL2, 10));
        Iterator it5 = listL2.iterator();
        while (it5.hasNext()) {
            z0 z0VarK = ((ti5.e2) it5.next()).k();
            kotlin.jvm.internal.o.f(z0VarK, "getDefaultType(...)");
            arrayList2.add(ok5.c.a(z0VarK));
        }
        return e2.c(e2Var, c1.o(n0.X0(arrayList, arrayList2)), false, 2, null);
    }
}
