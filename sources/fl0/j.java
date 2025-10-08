package fl0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class j extends w {

    /* renamed from: j, reason: collision with root package name */
    public static final f f231085j = new f(null);

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f231086i = oh5.h.b(oh5.i.f319903d, i.f231077d);

    @Override // yg.d3
    public yg.o2 a(yg.d3 d3Var) {
        j bgn = (j) d3Var;
        kotlin.jvm.internal.o.g(bgn, "bgn");
        return new g(bgn, this);
    }

    public final LinkedHashMap d() {
        return (LinkedHashMap) this.f231086i.getValue();
    }

    public final void e() {
        Collection collectionValues = d().values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Long lValueOf = Long.valueOf(ph5.n0.H0(collectionValues));
        if (!(lValueOf.longValue() > 0)) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            LinkedHashMap linkedHashMapD = d();
            ArrayList arrayList = new ArrayList(linkedHashMapD.size());
            Iterator it = linkedHashMapD.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(new oh5.l(((Map.Entry) it.next()).getKey(), Long.valueOf(fi5.d.c((((Number) r4.getValue()).floatValue() * 100.0f) / jLongValue))));
            }
            Map mapO = ph5.c1.o(ph5.n0.D0(arrayList, new h()));
            d().clear();
            d().putAll(mapO);
        }
    }
}
