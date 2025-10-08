package j23;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class k0 {

    /* renamed from: a */
    public static final Set f276226a;

    /* renamed from: b */
    public static final List f276227b;

    /* renamed from: c */
    public static final List f276228c;

    /* renamed from: d */
    public static final List f276229d;

    /* renamed from: e */
    public static final List f276230e;

    /* renamed from: f */
    public static final List f276231f;

    /* renamed from: g */
    public static final List f276232g;

    /* renamed from: h */
    public static final List f276233h;

    /* renamed from: i */
    public static final List f276234i;

    /* renamed from: j */
    public static final HashMap f276235j;

    /* renamed from: k */
    public static final HashMap f276236k;

    static {
        Set setY0 = ph5.z.y0(j0.values());
        f276226a = setY0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : setY0) {
            if (!((j0) obj).f276223i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((j0) it.next()).f276218d);
        }
        f276227b = ph5.n0.Q0(arrayList2);
        Set set = f276226a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : set) {
            if (((j0) obj2).f276223i) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            arrayList4.add(((j0) it5.next()).f276218d);
        }
        List listQ0 = ph5.n0.Q0(arrayList4);
        f276228c = listQ0;
        f276229d = ph5.n0.r0(f276227b, listQ0);
        Set set2 = f276226a;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : set2) {
            if (((j0) obj3).f276219e) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = new ArrayList(ph5.d0.q(arrayList5, 10));
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            arrayList6.add(((j0) it6.next()).f276218d);
        }
        f276230e = ph5.n0.Q0(arrayList6);
        Set set3 = f276226a;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj4 : set3) {
            if (((j0) obj4).f276220f) {
                arrayList7.add(obj4);
            }
        }
        ArrayList arrayList8 = new ArrayList(ph5.d0.q(arrayList7, 10));
        Iterator it7 = arrayList7.iterator();
        while (it7.hasNext()) {
            arrayList8.add(((j0) it7.next()).f276218d);
        }
        f276231f = ph5.n0.Q0(arrayList8);
        Set set4 = f276226a;
        ArrayList arrayList9 = new ArrayList();
        for (Object obj5 : set4) {
            if (((j0) obj5).f276221g) {
                arrayList9.add(obj5);
            }
        }
        ArrayList arrayList10 = new ArrayList(ph5.d0.q(arrayList9, 10));
        Iterator it8 = arrayList9.iterator();
        while (it8.hasNext()) {
            arrayList10.add(((j0) it8.next()).f276218d);
        }
        f276232g = ph5.n0.Q0(arrayList10);
        Set set5 = f276226a;
        ArrayList arrayList11 = new ArrayList();
        for (Object obj6 : set5) {
            if (((j0) obj6).f276222h) {
                arrayList11.add(obj6);
            }
        }
        ArrayList arrayList12 = new ArrayList(ph5.d0.q(arrayList11, 10));
        Iterator it9 = arrayList11.iterator();
        while (it9.hasNext()) {
            arrayList12.add(((j0) it9.next()).f276218d);
        }
        f276233h = ph5.n0.Q0(arrayList12);
        Set set6 = f276226a;
        ArrayList arrayList13 = new ArrayList();
        for (Object obj7 : set6) {
            if (((j0) obj7).f276224m) {
                arrayList13.add(obj7);
            }
        }
        ArrayList arrayList14 = new ArrayList(ph5.d0.q(arrayList13, 10));
        Iterator it10 = arrayList13.iterator();
        while (it10.hasNext()) {
            arrayList14.add(((j0) it10.next()).f276218d);
        }
        f276234i = ph5.n0.Q0(arrayList14);
        HashMap map = new HashMap();
        for (j0 j0Var : f276226a) {
            map.put(j0Var.f276218d, j0Var.f276225n);
        }
        f276235j = map;
        HashMap map2 = new HashMap();
        for (j0 j0Var2 : f276226a) {
            map2.put(j0Var2.f276225n, j0Var2.f276218d);
        }
        f276236k = map2;
    }
}
