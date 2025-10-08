package fl0;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class w extends yg.d3 {

    /* renamed from: h */
    public static final u f231217h = new u(null);

    /* renamed from: d */
    public yg.x2 f231218d = yg.x2.b(0L);

    /* renamed from: e */
    public final oh5.g f231219e = oh5.h.b(oh5.i.f319903d, v.f231207d);

    /* renamed from: f */
    public yg.x2 f231220f = yg.x2.b(0);

    /* renamed from: g */
    public yg.x2 f231221g = yg.x2.b(0L);

    public final List b() {
        return (List) this.f231219e.getValue();
    }

    public final void c() {
        Iterator it = b().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            Number number = ((r) it.next()).f231157e.f436542a;
            kotlin.jvm.internal.o.f(number, "get(...)");
            iIntValue += ((Integer) number).intValue();
        }
        this.f231220f = yg.x2.b(Integer.valueOf(iIntValue));
        Iterator it5 = b().iterator();
        long jLongValue = 0;
        while (it5.hasNext()) {
            Number number2 = ((r) it5.next()).f231158f.f436542a;
            kotlin.jvm.internal.o.f(number2, "get(...)");
            jLongValue += ((Long) number2).longValue();
        }
        this.f231221g = yg.x2.b(Long.valueOf(jLongValue));
    }
}
