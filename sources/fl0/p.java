package fl0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class p extends h0 {

    /* renamed from: m */
    public static final l f231136m = new l(null);

    /* renamed from: l */
    public final oh5.g f231137l = oh5.h.b(oh5.i.f319903d, o.f231126d);

    @Override // yg.d3
    public yg.o2 a(yg.d3 d3Var) {
        p bgn = (p) d3Var;
        kotlin.jvm.internal.o.g(bgn, "bgn");
        return new m(bgn, this);
    }

    public final LinkedHashMap e() {
        return (LinkedHashMap) this.f231137l.getValue();
    }

    public final void f() {
        Collection collectionValues = e().values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Long lValueOf = Long.valueOf(ph5.n0.H0(collectionValues));
        if (!(lValueOf.longValue() > 0)) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            LinkedHashMap linkedHashMapE = e();
            ArrayList arrayList = new ArrayList(linkedHashMapE.size());
            Iterator it = linkedHashMapE.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(new oh5.l(((Map.Entry) it.next()).getKey(), Long.valueOf(fi5.d.c((((Number) r4.getValue()).floatValue() * 100.0f) / jLongValue))));
            }
            Map mapO = ph5.c1.o(ph5.n0.D0(arrayList, new n()));
            e().clear();
            e().putAll(mapO);
        }
    }
}
