package fl0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class h0 extends yg.d3 {

    /* renamed from: k */
    public static final b0 f231064k = new b0(null);

    /* renamed from: d */
    public yg.x2 f231065d = yg.x2.b(0L);

    /* renamed from: e */
    public final oh5.g f231066e;

    /* renamed from: f */
    public final oh5.g f231067f;

    /* renamed from: g */
    public yg.x2 f231068g;

    /* renamed from: h */
    public yg.x2 f231069h;

    /* renamed from: i */
    public List f231070i;

    /* renamed from: j */
    public yg.x2 f231071j;

    public h0() {
        oh5.i iVar = oh5.i.f319903d;
        this.f231066e = oh5.h.b(iVar, e0.f231050d);
        this.f231067f = oh5.h.b(iVar, g0.f231060d);
        this.f231068g = yg.x2.b(0L);
        this.f231069h = yg.x2.b(0L);
        this.f231070i = ph5.p0.f327427d;
        this.f231071j = yg.x2.b(0L);
    }

    public final List b() {
        return (List) this.f231066e.getValue();
    }

    public final List c() {
        return (List) this.f231067f.getValue();
    }

    public final void d() {
        Long l16;
        Object next;
        Object next2;
        yg.x2 x2Var;
        yg.x2 x2Var2;
        Long l17;
        Iterator it = b().iterator();
        long jLongValue = 0;
        long jLongValue2 = 0;
        while (it.hasNext()) {
            Number number = ((d0) it.next()).f231036e.f436542a;
            kotlin.jvm.internal.o.f(number, "get(...)");
            jLongValue2 += ((Long) number).longValue();
        }
        this.f231068g = yg.x2.b(Long.valueOf(jLongValue2));
        Iterator it5 = c().iterator();
        long jLongValue3 = 0;
        while (it5.hasNext()) {
            Number number2 = ((d0) it5.next()).f231036e.f436542a;
            kotlin.jvm.internal.o.f(number2, "get(...)");
            jLongValue3 += ((Long) number2).longValue();
        }
        this.f231069h = yg.x2.b(Long.valueOf(jLongValue3));
        ArrayList arrayList = new ArrayList();
        List[] listArr = new List[2];
        List listB = b();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(listB, 10));
        Iterator it6 = listB.iterator();
        while (it6.hasNext()) {
            arrayList2.add(((d0) it6.next()).f231035d);
        }
        listArr[0] = arrayList2;
        List listC = c();
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(listC, 10));
        Iterator it7 = listC.iterator();
        while (it7.hasNext()) {
            arrayList3.add(((d0) it7.next()).f231035d);
        }
        listArr[1] = arrayList3;
        for (String str : ph5.n0.O(ph5.d0.r(ph5.c0.i(listArr)))) {
            Iterator it8 = b().iterator();
            while (true) {
                l16 = null;
                if (it8.hasNext()) {
                    next = it8.next();
                    if (kotlin.jvm.internal.o.b(((d0) next).f231035d, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            d0 d0Var = (d0) next;
            long jLongValue4 = (d0Var == null || (x2Var2 = d0Var.f231036e) == null || (l17 = (Long) x2Var2.f436542a) == null) ? 0L : l17.longValue();
            Iterator it9 = c().iterator();
            while (true) {
                if (it9.hasNext()) {
                    next2 = it9.next();
                    if (kotlin.jvm.internal.o.b(((d0) next2).f231035d, str)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            d0 d0Var2 = (d0) next2;
            if (d0Var2 != null && (x2Var = d0Var2.f231036e) != null) {
                l16 = (Long) x2Var.f436542a;
            }
            arrayList.add(new d0(str, jLongValue4 + (l16 == null ? 0L : l16.longValue())));
        }
        List listQ0 = ph5.n0.Q0(ph5.n0.D0(arrayList, new f0()));
        this.f231070i = listQ0;
        Iterator it10 = listQ0.iterator();
        while (it10.hasNext()) {
            Number number3 = ((d0) it10.next()).f231036e.f436542a;
            kotlin.jvm.internal.o.f(number3, "get(...)");
            jLongValue += ((Long) number3).longValue();
        }
        this.f231071j = yg.x2.b(Long.valueOf(jLongValue));
    }
}
