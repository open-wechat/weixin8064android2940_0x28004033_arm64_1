package fl0;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class a3 extends yg.d3 {

    /* renamed from: d, reason: collision with root package name */
    public yg.x2 f231013d = yg.x2.b(0L);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f231014e = oh5.h.b(oh5.i.f319903d, z2.f231252d);

    /* renamed from: f, reason: collision with root package name */
    public yg.x2 f231015f;

    public a3() {
        yg.x2.b(0);
        this.f231015f = yg.x2.b(0L);
    }

    public final List b() {
        return (List) this.f231014e.getValue();
    }

    public final void c() {
        Iterator it = b().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            Number number = ((w2) it.next()).f231229e.f436542a;
            kotlin.jvm.internal.o.f(number, "get(...)");
            iIntValue += ((Integer) number).intValue();
        }
        yg.x2.b(Integer.valueOf(iIntValue));
        Iterator it5 = b().iterator();
        long jLongValue = 0;
        while (it5.hasNext()) {
            Number number2 = ((w2) it5.next()).f231230f.f436542a;
            kotlin.jvm.internal.o.f(number2, "get(...)");
            jLongValue += ((Long) number2).longValue();
        }
        this.f231015f = yg.x2.b(Long.valueOf(jLongValue));
    }
}
