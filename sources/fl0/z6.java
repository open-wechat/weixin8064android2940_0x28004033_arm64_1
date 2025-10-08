package fl0;

import android.os.Handler;
import com.tencent.matrix.hook.junwind.PthreadHackJni;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@cv4.b
/* loaded from: classes8.dex */
public final class z6 extends bv4.w implements c70.p3 {

    /* renamed from: d */
    public static final f5 f231255d = new f5(null);

    /* renamed from: e */
    public static final oh5.g f231256e;

    /* renamed from: f */
    public static Handler f231257f;

    /* renamed from: g */
    public static boolean f231258g;

    /* renamed from: h */
    public static boolean f231259h;

    /* renamed from: i */
    public static final int f231260i;

    /* renamed from: m */
    public static final oh5.g f231261m;

    /* renamed from: n */
    public static boolean[] f231262n;

    static {
        oh5.h.a(d5.f231046d);
        f231256e = oh5.h.a(e5.f231053d);
        f231260i = 19;
        f231261m = oh5.h.a(c5.f231034d);
    }

    public void ga(List originTidSchedAffinityHolder) {
        Object next;
        kotlin.jvm.internal.o.g(originTidSchedAffinityHolder, "originTidSchedAffinityHolder");
        boolean z16 = (f231257f != null) && f231259h;
        StringBuilder sb6 = new StringBuilder("restoreAffinity: ");
        sb6.append(z16);
        sb6.append(", tidList=");
        ArrayList arrayList = new ArrayList(ph5.d0.q(originTidSchedAffinityHolder, 10));
        Iterator it = originTidSchedAffinityHolder.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Number) ((oh5.o) it.next()).f319915d).intValue()));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", sb6.toString(), null);
        if (z16) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it5 = originTidSchedAffinityHolder.iterator();
            while (it5.hasNext()) {
                oh5.o oVar = (oh5.o) it5.next();
                int iIntValue = ((Number) oVar.f319915d).intValue();
                boolean[] zArr = (boolean[]) oVar.f319916e;
                boolean[] zArr2 = (boolean[]) oVar.f319917f;
                try {
                    boolean[] zArrB = PthreadHackJni.b(iIntValue);
                    if (gh.c.a(zArrB)) {
                        if (Arrays.equals(zArrB, zArr2)) {
                            Integer numValueOf = Integer.valueOf(Arrays.equals(zArrB, zArr) ? 0 : PthreadHackJni.f(iIntValue, zArr));
                            Object arrayList2 = linkedHashMap.get(numValueOf);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                linkedHashMap.put(numValueOf, arrayList2);
                            }
                            Integer numValueOf2 = Integer.valueOf(iIntValue);
                            kotlin.jvm.internal.o.d(zArrB);
                            ((List) arrayList2).add(new oh5.o(numValueOf2, zArrB, zArr));
                        } else {
                            Object arrayList3 = linkedHashMap.get(-114514);
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                                linkedHashMap.put(-114514, arrayList3);
                            }
                            Integer numValueOf3 = Integer.valueOf(iIntValue);
                            kotlin.jvm.internal.o.d(zArrB);
                            ((List) arrayList3).add(new oh5.o(numValueOf3, zArrB, zArr));
                        }
                    }
                } catch (Exception unused) {
                }
            }
            List<Map.Entry> listD0 = ph5.n0.D0(linkedHashMap.entrySet(), new s6());
            int iC = ph5.b1.c(ph5.d0.q(listD0, 10));
            if (iC < 16) {
                iC = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC);
            for (Map.Entry entry : listD0) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                int iIntValue2 = ((Number) entry2.getKey()).intValue();
                List list = (List) entry2.getValue();
                if (iIntValue2 == -114514) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", "RESTORE affinity_skip: " + list.size(), null);
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Object obj : list) {
                        oh5.o oVar2 = (oh5.o) obj;
                        int iIntValue3 = ((Number) oVar2.f319915d).intValue();
                        String strB = gh.c.b((boolean[]) oVar2.f319917f);
                        Iterator it6 = p6.f231142b.d().iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next = it6.next();
                                if (((Number) ((oh5.o) next).f319915d).intValue() == iIntValue3) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        oh5.o oVar3 = (oh5.o) next;
                        String str = strB + ">>" + gh.c.b(oVar3 != null ? (boolean[]) oVar3.f319917f : null) + ">>" + gh.c.b((boolean[]) oVar2.f319916e);
                        Object arrayList4 = linkedHashMap3.get(str);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            linkedHashMap3.put(str, arrayList4);
                        }
                        ((List) arrayList4).add(obj);
                    }
                    List<Map.Entry> listD02 = ph5.n0.D0(linkedHashMap3.entrySet(), new v6());
                    int iC2 = ph5.b1.c(ph5.d0.q(listD02, 10));
                    if (iC2 < 16) {
                        iC2 = 16;
                    }
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(iC2);
                    for (Map.Entry entry3 : listD02) {
                        linkedHashMap4.put(entry3.getKey(), entry3.getValue());
                    }
                    for (Map.Entry entry4 : linkedHashMap4.entrySet()) {
                        String str2 = (String) entry4.getKey();
                        List list2 = (List) entry4.getValue();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", " - " + str2 + ": " + list2.size() + ", tids=" + ph5.n0.e0(list2, ",", null, null, 0, null, t6.f231187d, 30, null), null);
                    }
                } else if (iIntValue2 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", "RESTORE affinity_fail: " + list.size(), null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", " - " + iIntValue2 + ": tids=" + ph5.n0.e0(list, ",", null, null, 0, null, u6.f231206d, 30, null), null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", "RESTORE affinity_succ: " + list.size(), null);
                    StringBuilder sb7 = new StringBuilder(" - ");
                    sb7.append(iIntValue2);
                    sb7.append(": tids=");
                    ArrayList arrayList5 = new ArrayList(ph5.d0.q(list, 10));
                    Iterator it7 = list.iterator();
                    while (it7.hasNext()) {
                        arrayList5.add(Integer.valueOf(((Number) ((oh5.o) it7.next()).f319915d).intValue()));
                    }
                    sb7.append(ph5.n0.e0(arrayList5, ",", null, null, 0, null, null, 62, null));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", sb7.toString(), null);
                }
            }
        }
    }

    public c70.o3 ma(List tidList) {
        kotlin.jvm.internal.o.g(tidList, "tidList");
        boolean z16 = false;
        if ((f231257f != null) && f231259h) {
            z16 = true;
        }
        boolean[] zArr = f231262n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", "schedLowEnergyAffinity: " + z16 + ", tidList=" + tidList + ", targetCpuSet=" + zArr, null);
        c70.o3 o3Var = new c70.o3();
        if (zArr != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (z16 && gh.c.a(zArr)) {
                Iterator it = tidList.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    try {
                        boolean[] zArrB = PthreadHackJni.b(iIntValue);
                        if (gh.c.a(zArrB)) {
                            if (Arrays.equals(zArr, zArrB)) {
                                boolean[] zArrE = gh.c.e();
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append("cpuSet conflict: curr=");
                                String string = Arrays.toString(zArrB);
                                kotlin.jvm.internal.o.f(string, "toString(...)");
                                sb6.append(string);
                                sb6.append(", reNice=");
                                String string2 = Arrays.toString(zArrE);
                                kotlin.jvm.internal.o.f(string2, "toString(...)");
                                sb6.append(string2);
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ThreadSchedFeatureService", sb6.toString(), null);
                                if (gh.c.a(zArrE)) {
                                    kotlin.jvm.internal.o.d(zArrE);
                                    if (!Arrays.equals(zArrE, zArrB)) {
                                        Integer numValueOf = Integer.valueOf(PthreadHackJni.f(iIntValue, zArrE));
                                        Object arrayList = linkedHashMap.get(numValueOf);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            linkedHashMap.put(numValueOf, arrayList);
                                        }
                                        Integer numValueOf2 = Integer.valueOf(iIntValue);
                                        kotlin.jvm.internal.o.d(zArrB);
                                        ((List) arrayList).add(new oh5.o(numValueOf2, zArrB, zArrE));
                                    }
                                }
                            } else {
                                Integer numValueOf3 = Integer.valueOf(PthreadHackJni.f(iIntValue, zArr));
                                Object arrayList2 = linkedHashMap.get(numValueOf3);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    linkedHashMap.put(numValueOf3, arrayList2);
                                }
                                Integer numValueOf4 = Integer.valueOf(iIntValue);
                                kotlin.jvm.internal.o.d(zArrB);
                                ((List) arrayList2).add(new oh5.o(numValueOf4, zArrB, zArr));
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            List<Map.Entry> listD0 = ph5.n0.D0(linkedHashMap.entrySet(), new x6());
            int i16 = 10;
            int iC = ph5.b1.c(ph5.d0.q(listD0, 10));
            if (iC < 16) {
                iC = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC);
            for (Map.Entry entry : listD0) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                int iIntValue2 = ((Number) entry2.getKey()).intValue();
                List list = (List) entry2.getValue();
                if (iIntValue2 == 0) {
                    List listD02 = ph5.n0.D0(list, new y6());
                    synchronized (o3Var) {
                        List listB = o3Var.b();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listD02) {
                            if (!o3Var.b().contains((oh5.o) obj)) {
                                arrayList3.add(obj);
                            }
                        }
                        listB.addAll(arrayList3);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", "REDUCE affinity_succ: " + list.size(), null);
                    StringBuilder sb7 = new StringBuilder(" - ");
                    sb7.append(iIntValue2);
                    sb7.append(": tids=");
                    ArrayList arrayList4 = new ArrayList(ph5.d0.q(list, i16));
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        arrayList4.add(Integer.valueOf(((Number) ((oh5.o) it5.next()).f319915d).intValue()));
                    }
                    sb7.append(ph5.n0.e0(arrayList4, ",", null, null, 0, null, null, 62, null));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", sb7.toString(), null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", "REDUCE affinity_fail: " + list.size(), null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadSchedFeatureService", " - " + iIntValue2 + ": tids=" + ph5.n0.e0(list, ",", null, null, 0, null, w6.f231237d, 30, null), null);
                    i16 = 10;
                }
            }
        }
        return o3Var;
    }
}
