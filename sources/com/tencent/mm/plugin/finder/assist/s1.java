package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Objects;
import nt0.kc;
import wq4.l04;
import wq4.m04;

/* loaded from: classes2.dex */
public final class s1 {

    /* renamed from: a */
    public static final s1 f97055a = new s1();

    /* renamed from: b */
    public static final int f97056b;

    /* renamed from: c */
    public static final int f97057c;

    static {
        a20 a20Var = a20.f118939a;
        f97056b = ((Number) ((o32.g) ((oh5.n) a20.D7).getValue()).p()).intValue();
        f97057c = ((Number) ((o32.g) ((oh5.n) a20.E7).getValue()).p()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Iterable] */
    public final boolean a(int i16, Long l16) {
        int iIntValue;
        ?? arrayList;
        m04 m04VarB = b();
        if (m04VarB == null) {
            return true;
        }
        boolean zContains = ((ArrayList) a20.f119160ob).contains(Integer.valueOf(i16));
        s1 s1Var = f97055a;
        l04 l04Var = null;
        if (zContains) {
            iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119085jb).getValue()).p()).intValue();
            LinkedList carouselData = m04VarB.f404569d;
            kotlin.jvm.internal.o.f(carouselData, "carouselData");
            arrayList = new ArrayList();
            for (Object obj : carouselData) {
                if (((ArrayList) a20.f119160ob).contains(Integer.valueOf(((l04) obj).f403638e))) {
                    arrayList.add(obj);
                }
            }
        } else if (c(i16)) {
            a20 a20Var = a20.f118939a;
            iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119095k6).getValue()).p()).intValue();
            LinkedList carouselData2 = m04VarB.f404569d;
            kotlin.jvm.internal.o.f(carouselData2, "carouselData");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : carouselData2) {
                if (s1Var.c(((l04) obj2).f403638e)) {
                    arrayList2.add(obj2);
                }
            }
            arrayList = arrayList2;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderCarouselStrategy", "Unhandled new jump carousel business type:" + i16 + ". Use music desc carousel quota.", null);
            a20 a20Var2 = a20.f118939a;
            iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119095k6).getValue()).p()).intValue();
            arrayList = ph5.p0.f327427d;
        }
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (l04 l04Var2 : arrayList) {
            long jC = kc.c();
            LinkedList showTimestamps = l04Var2.f403639f;
            kotlin.jvm.internal.o.f(showTimestamps, "showTimestamps");
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : showTimestamps) {
                Long l17 = (Long) obj3;
                kotlin.jvm.internal.o.d(l17);
                if (((double) (jC - l17.longValue())) / 1000.0d <= 86400.0d) {
                    arrayList4.add(obj3);
                }
            }
            arrayList3.add(Integer.valueOf(arrayList4.size()));
        }
        Iterator it = arrayList3.iterator();
        int iIntValue2 = 0;
        while (it.hasNext()) {
            iIntValue2 += ((Number) it.next()).intValue();
        }
        if (iIntValue2 >= iIntValue) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCarouselStrategy", "today show count exceed. showCountDayLimit=" + iIntValue + ", todayShowCount=" + iIntValue2, null);
            return false;
        }
        LinkedList carouselData3 = m04VarB.f404569d;
        kotlin.jvm.internal.o.f(carouselData3, "carouselData");
        Iterator it5 = carouselData3.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            ?? next = it5.next();
            if (l16 != null && ((l04) next).f403637d == l16.longValue()) {
                l04Var = next;
                break;
            }
        }
        l04 l04Var3 = l04Var;
        if (l04Var3 == null) {
            return true;
        }
        int iIntValue3 = ((Number) ((o32.g) ((oh5.n) a20.f119110l6).getValue()).p()).intValue();
        long jC2 = kc.c();
        LinkedList showTimestamps2 = l04Var3.f403639f;
        kotlin.jvm.internal.o.f(showTimestamps2, "showTimestamps");
        Iterator it6 = showTimestamps2.iterator();
        if (!it6.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it6.next();
        while (it6.hasNext()) {
            Comparable comparable2 = (Comparable) it6.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        Long l18 = (Long) comparable;
        long j16 = 60;
        return (((jC2 - (l18 == null ? 0L : l18.longValue())) / ((long) 1000)) / j16) / j16 >= ((long) iIntValue3);
    }

    public final m04 b() {
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_CAROUSEL_DATA_LIST_STRING_SYNC, "");
        kotlin.jvm.internal.o.d(strV);
        if (!(strV.length() > 0)) {
            return null;
        }
        try {
            m04 m04Var = new m04();
            m04Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strV));
            return m04Var;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderCarouselStrategy", th6.getMessage(), null);
            return null;
        }
    }

    public final boolean c(int i16) {
        return i16 == 18 || i16 == 21 || i16 == 61;
    }

    public final void d(int i16, long j16) {
        Object next;
        m04 m04VarB = b();
        if (m04VarB == null) {
            m04VarB = new m04();
        }
        LinkedList carouselData = m04VarB.f404569d;
        kotlin.jvm.internal.o.f(carouselData, "carouselData");
        Iterator it = carouselData.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((l04) next).f403637d == j16) {
                    break;
                }
            }
        }
        l04 l04Var = (l04) next;
        if (l04Var == null) {
            l04Var = new l04();
            l04Var.f403637d = j16;
            l04Var.f403638e = i16;
        }
        l04Var.f403639f.add(Long.valueOf(kc.c()));
        LinkedList carouselData2 = m04VarB.f404569d;
        kotlin.jvm.internal.o.f(carouselData2, "carouselData");
        ph5.h0.A(carouselData2, new r1(j16));
        m04VarB.f404569d.add(l04Var);
        Objects.toString(l04Var.f403639f);
        if (m04VarB.f404569d.size() > 50) {
            LinkedList carouselData3 = m04VarB.f404569d;
            kotlin.jvm.internal.o.f(carouselData3, "carouselData");
            m04VarB.f404569d = new LinkedList(ph5.n0.J0(carouselData3, 50));
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_CAROUSEL_DATA_LIST_STRING_SYNC, com.tencent.mm.sdk.platformtools.x8.l(m04VarB.toByteArray()));
    }
}
