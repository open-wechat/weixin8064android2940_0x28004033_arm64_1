package br1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import cr1.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import sq1.d;
import ym5.l;
import zr1.g;
import zr1.i;

/* loaded from: classes14.dex */
public abstract class a {

    /* renamed from: a */
    public static int f17489a;

    /* renamed from: b */
    public static final dr1.b f17490b = new dr1.b();

    /* renamed from: c */
    public static final dr1.a f17491c = new dr1.a();

    public static void a(or1.a aVar) {
        if (aVar == null) {
            return;
        }
        dr1.b bVar = f17490b;
        bVar.getClass();
        String str = aVar.f321474d + "_" + aVar.f321471a;
        if (l.e(str)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) bVar.f215666a;
        if (concurrentHashMap.containsKey(str)) {
            cr1.b bVar2 = (cr1.b) concurrentHashMap.remove(str);
            if (bVar2 != null) {
                bVar2.a();
            }
            m2.j("Amoeba.PageDataEntityStorage", "[clear] page : " + aVar + ", mPageDataMap size : " + concurrentHashMap.size(), null);
        }
    }

    public static int b(Object obj) {
        cr1.b bVarJ = j(obj, false);
        if (bVarJ == null) {
            return 0;
        }
        return bVarJ.f205507d;
    }

    public static boolean c(Object obj, String str, boolean z16) {
        if (obj != null && !l.e(str)) {
            cr1.b bVarJ = j(obj, false);
            Object obj2 = (bVarJ == null || l.e(str)) ? null : ((ConcurrentHashMap) bVarJ.f205514k).get(str);
            if (obj2 != null && (obj2 instanceof Boolean)) {
                return ((Boolean) obj2).booleanValue();
            }
        }
        return z16;
    }

    public static boolean d(Object obj, String str, boolean z16) {
        Object objA;
        return (obj == null || l.e(str) || (objA = er1.b.a(l(obj, false), str)) == null || !(objA instanceof Boolean)) ? z16 : ((Boolean) objA).booleanValue();
    }

    public static double e(Object obj, String str, double d16) {
        Object objA;
        return (obj == null || l.e(str) || (objA = er1.b.a(l(obj, false), str)) == null || !(objA instanceof Double)) ? d16 : ((Double) objA).doubleValue();
    }

    public static int f(Object obj, String str, int i16) {
        Object objA;
        return (obj == null || l.e(str) || (objA = er1.b.a(l(obj, false), str)) == null || !(objA instanceof Integer)) ? i16 : ((Integer) objA).intValue();
    }

    public static long g(Object obj, String str, long j16) {
        Object objA;
        return (obj == null || l.e(str) || (objA = er1.b.a(l(obj, false), str)) == null || !(objA instanceof Long)) ? j16 : ((Long) objA).longValue();
    }

    public static cr1.a h(Object obj, boolean z16) {
        if (obj == null) {
            return null;
        }
        dr1.a aVar = f17491c;
        cr1.a aVar2 = (cr1.a) ((WeakHashMap) aVar.f215665a).get(obj);
        if (aVar2 != null || !z16) {
            return aVar2;
        }
        cr1.a aVar3 = new cr1.a();
        aVar.getClass();
        ((WeakHashMap) aVar.f215665a).put(obj, aVar3);
        return aVar3;
    }

    public static Map i(Object obj, String str) {
        cr1.a aVarH;
        List list;
        Object obj2;
        if (obj == null || l.e(str) || (aVarH = h(obj, false)) == null || (list = aVarH.f205500c) == null || ((CopyOnWriteArrayList) list).size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            tq1.a aVar = (tq1.a) it.next();
            Map map2 = new HashMap();
            try {
                map2 = aVar.b(str);
            } catch (Exception e16) {
                m2.e("Amoeba.DataEntityOperator", "[getObjectDynamicParams] getDynamicParams throw Exception : " + e16.getMessage(), null);
            }
            if (map2 != null && map2.size() > 0) {
                for (String str2 : map2.keySet()) {
                    if (!l.e(str2) && (obj2 = map2.get(str2)) != null) {
                        map.put(str2, obj2);
                    }
                }
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static cr1.b j(java.lang.Object r6, boolean r7) {
        /*
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof or1.a
            if (r1 == 0) goto L9
            goto Lf
        L9:
            or1.a r1 = new or1.a
            r1.<init>(r6)
            r6 = r1
        Lf:
            dr1.b r1 = br1.a.f17490b
            r1.getClass()
            boolean r2 = r6 instanceof or1.a
            java.lang.String r3 = "_"
            if (r2 != 0) goto L1b
            goto L45
        L1b:
            r2 = r6
            or1.a r2 = (or1.a) r2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.f321474d
            r4.append(r5)
            r4.append(r3)
            int r2 = r2.f321471a
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            boolean r4 = ym5.l.e(r2)
            if (r4 != 0) goto L45
            java.util.Map r4 = r1.f215666a
            java.util.concurrent.ConcurrentHashMap r4 = (java.util.concurrent.ConcurrentHashMap) r4
            java.lang.Object r2 = r4.get(r2)
            cr1.b r2 = (cr1.b) r2
            goto L46
        L45:
            r2 = r0
        L46:
            if (r2 != 0) goto L9a
            if (r7 == 0) goto L9a
            cr1.b r2 = new cr1.b
            r2.<init>()
            r1.getClass()
            boolean r7 = r6 instanceof or1.a
            if (r7 == 0) goto L9a
            or1.a r6 = (or1.a) r6
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r4 = r6.f321474d
            r7.append(r4)
            r7.append(r3)
            int r3 = r6.f321471a
            r7.append(r3)
            java.lang.String r7 = r7.toString()
            boolean r3 = ym5.l.e(r7)
            if (r3 != 0) goto L9a
            java.util.Map r1 = r1.f215666a
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            r1.put(r7, r2)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r3 = "[save] page : "
            r7.<init>(r3)
            r7.append(r6)
            java.lang.String r6 = ", mPageDataMap size : "
            r7.append(r6)
            int r6 = r1.size()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "Amoeba.PageDataEntityStorage"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r0)
        L9a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br1.a.j(java.lang.Object, boolean):cr1.b");
    }

    public static int k(Object obj) {
        cr1.b bVarJ = j(obj, false);
        if (bVarJ == null) {
            return 0;
        }
        return bVarJ.f205504a;
    }

    public static c l(Object obj, boolean z16) {
        c cVar = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof View) {
            try {
                Object tag = ((View) obj).getTag(R.id.p1e);
                if (tag instanceof c) {
                    cVar = (c) tag;
                }
            } catch (Throwable unused) {
            }
        }
        if (cVar == null && z16) {
            cVar = new c();
            if (obj instanceof View) {
                try {
                    ((View) obj).setTag(R.id.p1e, cVar);
                } catch (Throwable unused2) {
                }
            }
        }
        return cVar;
    }

    public static String m(Object obj) {
        c cVarL = l(obj, false);
        if (cVarL == null) {
            return null;
        }
        return cVarL.f205525a;
    }

    public static int n(Object obj) {
        int iIntValue = 0;
        c cVarL = l(obj, false);
        if (cVarL != null) {
            Iterator it = ((ConcurrentHashMap) cVarL.f205533i).keySet().iterator();
            while (it.hasNext()) {
                iIntValue |= ((Integer) it.next()).intValue();
            }
        }
        return iIntValue;
    }

    public static boolean o(Object obj) {
        if (obj == null) {
            return false;
        }
        return !l.e(m(obj));
    }

    public static void p(Object obj) {
        final cr1.b bVarJ;
        if (obj == null || (bVarJ = j(obj, false)) == null) {
            return;
        }
        final HashMap map = new HashMap();
        final HashMap map2 = new HashMap();
        final HashMap map3 = new HashMap();
        List listA = er1.a.a(j(obj, false));
        if (listA != null) {
            ArrayList arrayList = (ArrayList) listA;
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    tq1.a aVar = (tq1.a) it.next();
                    map.putAll(aVar.b("biz_out"));
                    map2.putAll(aVar.b("session_out"));
                    map3.putAll(aVar.b("page_out"));
                }
            }
        }
        i.b(new Runnable() { // from class: br1.a$$a
            @Override // java.lang.Runnable
            public final void run() {
                cr1.b bVar = bVarJ;
                ((ConcurrentHashMap) bVar.f205522s).clear();
                Map map4 = map;
                for (String str : map4.keySet()) {
                    Object obj2 = map4.get(str);
                    if (obj2 != null) {
                        ((ConcurrentHashMap) bVar.f205522s).put(str, obj2);
                    }
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) bVar.f205523t;
                concurrentHashMap.clear();
                Map map5 = map2;
                for (String str2 : map5.keySet()) {
                    Object obj3 = map5.get(str2);
                    if (obj3 != null) {
                        concurrentHashMap.put(str2, obj3);
                    }
                }
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) bVar.f205524u;
                concurrentHashMap2.clear();
                Map map6 = map3;
                for (String str3 : map6.keySet()) {
                    Object obj4 = map6.get(str3);
                    if (obj4 != null) {
                        concurrentHashMap2.put(str3, obj4);
                    }
                }
            }
        });
    }

    public static void q(Object obj, String str, Object obj2) {
        er1.b.c(l(obj, true), str, obj2);
    }

    public static void r(Object obj, Map map) {
        Object obj2;
        cr1.b bVarJ = j(obj, true);
        if (bVarJ == null || map == null || map.size() <= 0) {
            return;
        }
        for (String str : map.keySet()) {
            if (!l.e(str) && (obj2 = map.get(str)) != null) {
                ((ConcurrentHashMap) bVarJ.f205508e).put(str, obj2);
            }
        }
    }

    public static void s(Object obj, int i16, int i17, int i18, boolean z16, boolean z17) {
        List listB;
        boolean z18;
        cr1.b bVarJ = j(obj, true);
        if (bVarJ == null || (listB = g.b(i16)) == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) listB;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) bVarJ.f205515l;
                List arrayList2 = (List) concurrentHashMap.get(Integer.valueOf(iIntValue));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    concurrentHashMap.put(Integer.valueOf(iIntValue), arrayList2);
                }
                Iterator it5 = arrayList2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z18 = false;
                        break;
                    }
                    d dVar = (d) it5.next();
                    if (dVar.f357940a == i17 && dVar.f357941b == i18 && dVar.f357942c == z16 && dVar.f357943d == z17) {
                        z18 = true;
                        break;
                    }
                }
                if (!z18) {
                    d dVar2 = new d();
                    dVar2.f357940a = i17;
                    dVar2.f357941b = i18;
                    dVar2.f357942c = z16;
                    dVar2.f357943d = z17;
                    arrayList2.add(dVar2);
                }
            }
        }
    }

    public static void t(Object obj, String str, long j16) {
        c cVarL;
        if (obj == null || l.e(str) || j16 < 0 || (cVarL = l(obj, true)) == null) {
            return;
        }
        ((ConcurrentHashMap) cVarL.f205535k).put(str, Long.valueOf(j16));
    }

    public static void u(Object obj, String str) {
        if (obj == null || l.e(str)) {
            return;
        }
        if (l.c(str, "view_clk")) {
            q(obj, "view_clk_count", Integer.valueOf(f(obj, "view_clk_count", 0) + 1));
        } else if (l.c(str, "view_exp")) {
            q(obj, "view_exp_count", Integer.valueOf(f(obj, "view_exp_count", 0) + 1));
        } else if (l.c(str, "view_unexp")) {
            q(obj, "view_unexp_count", Integer.valueOf(f(obj, "view_unexp_count", 0) + 1));
        }
    }
}
