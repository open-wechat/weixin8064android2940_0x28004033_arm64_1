package qi5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ph5.d0;
import ph5.n0;

/* loaded from: classes14.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f337489a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final Set f337490b;

    static {
        Set<r> set = r.f337505h;
        ArrayList arrayList = new ArrayList(d0.q(set, 10));
        for (r primitiveType : set) {
            kotlin.jvm.internal.o.g(primitiveType, "primitiveType");
            arrayList.add(x.f337566k.c(primitiveType.f337515d));
        }
        sj5.c cVarH = w.f337536g.h();
        kotlin.jvm.internal.o.f(cVarH, "toSafe(...)");
        List listS0 = n0.s0(arrayList, cVarH);
        sj5.c cVarH2 = w.f337538i.h();
        kotlin.jvm.internal.o.f(cVarH2, "toSafe(...)");
        List listS02 = n0.s0(listS0, cVarH2);
        sj5.c cVarH3 = w.f337540k.h();
        kotlin.jvm.internal.o.f(cVarH3, "toSafe(...)");
        List listS03 = n0.s0(listS02, cVarH3);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((ArrayList) listS03).iterator();
        while (it.hasNext()) {
            linkedHashSet.add(sj5.b.l((sj5.c) it.next()));
        }
        f337490b = linkedHashSet;
    }
}
