package rg;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class t1 extends yg.d3 {

    /* renamed from: i */
    public static final p1 f345397i = new p1(null);

    /* renamed from: d */
    public final int f345398d;

    /* renamed from: e */
    public yg.x2 f345399e = yg.x2.b(0L);

    /* renamed from: f */
    public yg.x2 f345400f = yg.x2.b(0);

    /* renamed from: g */
    public final oh5.g f345401g = oh5.h.b(oh5.i.f319903d, s1.f345390d);

    /* renamed from: h */
    public yg.x2 f345402h;

    public t1(int i16) {
        this.f345398d = i16;
        yg.x2.b(0);
        this.f345402h = yg.x2.b(0L);
    }

    public int b() {
        return this.f345398d;
    }

    public final List c() {
        return (List) this.f345401g.getValue();
    }

    public final void d() {
        Iterator it = c().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            Number number = ((r1) it.next()).f345384e.f436542a;
            kotlin.jvm.internal.o.f(number, "get(...)");
            iIntValue += ((Integer) number).intValue();
        }
        yg.x2.b(Integer.valueOf(iIntValue));
        Iterator it5 = c().iterator();
        long jLongValue = 0;
        while (it5.hasNext()) {
            Number number2 = ((r1) it5.next()).f345385f.f436542a;
            kotlin.jvm.internal.o.f(number2, "get(...)");
            jLongValue += ((Long) number2).longValue();
        }
        this.f345402h = yg.x2.b(Long.valueOf(jLongValue));
    }

    public final float e(long j16, long j17) {
        return ((j16 * b()) * 100.0f) / j17;
    }
}
