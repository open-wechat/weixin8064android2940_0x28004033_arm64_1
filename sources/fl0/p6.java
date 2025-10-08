package fl0;

import android.os.Handler;
import android.os.Process;
import com.tencent.matrix.hook.junwind.PthreadHackJni;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class p6 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b */
    public static final p6 f231142b = new p6();

    /* renamed from: c */
    public static final oh5.g f231143c;

    /* renamed from: d */
    public static final oh5.g f231144d;

    /* renamed from: e */
    public static final oh5.g f231145e;

    /* renamed from: f */
    public static final oh5.g f231146f;

    /* renamed from: g */
    public static final oh5.g f231147g;

    /* renamed from: h */
    public static final oh5.g f231148h;

    /* renamed from: i */
    public static final oh5.g f231149i;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f231143c = oh5.h.b(iVar, o6.f231135d);
        f231144d = oh5.h.b(iVar, n6.f231125d);
        f231145e = oh5.h.b(iVar, h6.f231076d);
        f231146f = oh5.h.b(iVar, j6.f231093d);
        f231147g = oh5.h.b(iVar, i6.f231084d);
        f231148h = oh5.h.a(h5.f231075d);
        f231149i = oh5.h.a(l6.f231112d);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        if (f()) {
            Handler handler = z6.f231257f;
            kotlin.jvm.internal.o.d(handler);
            oh5.g gVar = f231148h;
            handler.removeCallbacks((Runnable) ((oh5.n) gVar).getValue());
            Handler handler2 = z6.f231257f;
            kotlin.jvm.internal.o.d(handler2);
            handler2.removeCallbacks((Runnable) ((oh5.n) f231149i).getValue());
            Handler handler3 = z6.f231257f;
            kotlin.jvm.internal.o.d(handler3);
            handler3.postDelayed((Runnable) ((oh5.n) gVar).getValue(), 300000);
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        if (f()) {
            Handler handler = z6.f231257f;
            kotlin.jvm.internal.o.d(handler);
            handler.removeCallbacks((Runnable) ((oh5.n) f231148h).getValue());
            Handler handler2 = z6.f231257f;
            kotlin.jvm.internal.o.d(handler2);
            oh5.g gVar = f231149i;
            handler2.removeCallbacks((Runnable) ((oh5.n) gVar).getValue());
            Handler handler3 = z6.f231257f;
            kotlin.jvm.internal.o.d(handler3);
            handler3.post((Runnable) ((oh5.n) gVar).getValue());
        }
    }

    public final List c() {
        return (List) f231145e.getValue();
    }

    public final List d() {
        return (List) f231147g.getValue();
    }

    public final List e() {
        return (List) f231144d.getValue();
    }

    public final boolean f() {
        boolean z16;
        ((z6) ((c70.p3) bv4.n0.c(c70.p3.class))).getClass();
        if (z6.f231257f != null) {
            oh5.g gVar = f231143c;
            synchronized (((Set) gVar.getValue())) {
                z16 = !((Set) gVar.getValue()).isEmpty();
            }
            if (z16) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:261:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 1762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fl0.p6.g():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h() {
        Object next;
        Object next2;
        oh5.l lVar;
        Object next3;
        Object obj;
        Object next4;
        int iNativeSetTidSchedPolicy;
        Handler handler;
        if (f()) {
            f5 f5Var = z6.f231255d;
            if (((Boolean) ((oh5.n) z6.f231256e).getValue()).booleanValue() && (handler = z6.f231257f) != null) {
                handler.post(t5.f231186d);
            }
            synchronized (c()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                StringBuilder sb6 = new StringBuilder("RESTORE thread activity: ");
                p6 p6Var = f231142b;
                sb6.append(p6Var.c().size());
                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", sb6.toString());
                for (oh5.o oVar : p6Var.c()) {
                    int iIntValue = ((Number) oVar.a()).intValue();
                    int iIntValue2 = ((Number) oVar.b()).intValue();
                    int iIntValue3 = ((Number) oVar.c()).intValue();
                    try {
                        if (dh.u1.b(Process.myPid(), iIntValue)) {
                            if (f231142b.f() && z6.f231258g) {
                                Iterator it = ((List) f231146f.getValue()).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next4 = it.next();
                                        if (((Number) ((oh5.o) next4).d()).intValue() == iIntValue) {
                                            break;
                                        }
                                    } else {
                                        next4 = null;
                                        break;
                                    }
                                }
                                oh5.o oVar2 = (oh5.o) next4;
                                if (oVar2 != null) {
                                    oh5.l lVar2 = (oh5.l) oVar2.b();
                                    oh5.l lVar3 = (oh5.l) oVar2.c();
                                    try {
                                        oh5.l lVarC = PthreadHackJni.c(iIntValue);
                                        int iIntValue4 = ((Number) lVarC.a()).intValue();
                                        int iIntValue5 = ((Number) lVarC.b()).intValue();
                                        if (!(iIntValue4 == ((Number) lVar3.c()).intValue() && iIntValue5 == ((Number) lVar3.d()).intValue()) && ph5.p1.d(0, 3, 5, lVar2.c()).contains(Integer.valueOf(iIntValue4))) {
                                            Object arrayList = linkedHashMap2.get(-114514);
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                                linkedHashMap2.put(-114514, arrayList);
                                            }
                                            ((List) arrayList).add(new oh5.o(Integer.valueOf(iIntValue), new oh5.l(Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5)), lVar2));
                                        } else {
                                            if (iIntValue4 == ((Number) lVar2.c()).intValue() && iIntValue5 == ((Number) lVar2.d()).intValue()) {
                                                iNativeSetTidSchedPolicy = 0;
                                            } else {
                                                int iIntValue6 = ((Number) lVar2.c()).intValue();
                                                int iIntValue7 = ((Number) lVar2.d()).intValue();
                                                PthreadHackJni.f34067c.a();
                                                iNativeSetTidSchedPolicy = PthreadHackJni.nativeSetTidSchedPolicy(iIntValue, iIntValue6, iIntValue7);
                                            }
                                            Integer numValueOf = Integer.valueOf(iNativeSetTidSchedPolicy);
                                            Object arrayList2 = linkedHashMap2.get(numValueOf);
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                                linkedHashMap2.put(numValueOf, arrayList2);
                                            }
                                            ((List) arrayList2).add(new oh5.o(Integer.valueOf(iIntValue), new oh5.l(Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5)), lVar2));
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            p6 p6Var2 = f231142b;
                            if (p6Var2.f() && z6.f231259h) {
                                Iterator it5 = p6Var2.d().iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    Object next5 = it5.next();
                                    if (((Number) ((oh5.o) next5).d()).intValue() == iIntValue) {
                                        obj = next5;
                                        break;
                                    }
                                }
                                oh5.o oVar3 = (oh5.o) obj;
                                if (oVar3 != null) {
                                    boolean[] zArr = (boolean[]) oVar3.b();
                                    boolean[] zArr2 = (boolean[]) oVar3.c();
                                    try {
                                        boolean[] zArrB = PthreadHackJni.b(iIntValue);
                                        if (gh.c.a(zArrB)) {
                                            if (Arrays.equals(zArrB, zArr2)) {
                                                Integer numValueOf2 = Integer.valueOf(Arrays.equals(zArrB, zArr) ? 0 : PthreadHackJni.f(iIntValue, zArr));
                                                Object arrayList3 = linkedHashMap3.get(numValueOf2);
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                    linkedHashMap3.put(numValueOf2, arrayList3);
                                                }
                                                Integer numValueOf3 = Integer.valueOf(iIntValue);
                                                kotlin.jvm.internal.o.d(zArrB);
                                                ((List) arrayList3).add(new oh5.o(numValueOf3, zArrB, zArr));
                                            } else {
                                                Object arrayList4 = linkedHashMap3.get(-114514);
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                    linkedHashMap3.put(-114514, arrayList4);
                                                }
                                                Integer numValueOf4 = Integer.valueOf(iIntValue);
                                                kotlin.jvm.internal.o.d(zArrB);
                                                ((List) arrayList4).add(new oh5.o(numValueOf4, zArrB, zArr));
                                            }
                                        }
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                            int threadPriority = Process.getThreadPriority(iIntValue);
                            if (threadPriority != iIntValue3) {
                                Object arrayList5 = linkedHashMap.get(-114514);
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                    linkedHashMap.put(-114514, arrayList5);
                                }
                                ((List) arrayList5).add(new oh5.o(Integer.valueOf(iIntValue), Integer.valueOf(threadPriority), Integer.valueOf(iIntValue2)));
                            } else {
                                if (threadPriority != iIntValue2) {
                                    Process.setThreadPriority(iIntValue, iIntValue2);
                                }
                                Object arrayList6 = linkedHashMap.get(0);
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                    linkedHashMap.put(0, arrayList6);
                                }
                                ((List) arrayList6).add(new oh5.o(Integer.valueOf(iIntValue), Integer.valueOf(threadPriority), Integer.valueOf(iIntValue2)));
                            }
                        }
                    } catch (Exception unused3) {
                        Object arrayList7 = linkedHashMap.get(-1);
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            linkedHashMap.put(-1, arrayList7);
                        }
                        ((List) arrayList7).add(new oh5.o(Integer.valueOf(iIntValue), 0, 0));
                    }
                }
                List<Map.Entry> listD0 = ph5.n0.D0(linkedHashMap.entrySet(), new a6());
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(ji5.p.b(ph5.b1.c(ph5.d0.q(listD0, 10)), 16));
                for (Map.Entry entry : listD0) {
                    oh5.l lVarA = oh5.p.a(entry.getKey(), entry.getValue());
                    linkedHashMap4.put(lVarA.c(), lVarA.d());
                }
                for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                    int iIntValue8 = ((Number) entry2.getKey()).intValue();
                    List list = (List) entry2.getValue();
                    if (iIntValue8 == -114514) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", "RESTORE nice_skip: " + list.size());
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                        for (Object obj2 : list) {
                            oh5.o oVar4 = (oh5.o) obj2;
                            int iIntValue9 = ((Number) oVar4.d()).intValue();
                            int iIntValue10 = ((Number) oVar4.f()).intValue();
                            Iterator it6 = f231142b.c().iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    next3 = it6.next();
                                    if (((Number) ((oh5.o) next3).d()).intValue() == iIntValue9) {
                                        break;
                                    }
                                } else {
                                    next3 = null;
                                    break;
                                }
                            }
                            oh5.o oVar5 = (oh5.o) next3;
                            Integer num = oVar5 != null ? (Integer) oVar5.f() : null;
                            String str = iIntValue10 + ">>" + num + ">>" + ((Number) oVar4.e()).intValue();
                            Object arrayList8 = linkedHashMap5.get(str);
                            if (arrayList8 == null) {
                                arrayList8 = new ArrayList();
                                linkedHashMap5.put(str, arrayList8);
                            }
                            ((List) arrayList8).add(obj2);
                        }
                        List<Map.Entry> listD02 = ph5.n0.D0(linkedHashMap5.entrySet(), new e6());
                        LinkedHashMap linkedHashMap6 = new LinkedHashMap(ji5.p.b(ph5.b1.c(ph5.d0.q(listD02, 10)), 16));
                        for (Map.Entry entry3 : listD02) {
                            oh5.l lVarA2 = oh5.p.a(entry3.getKey(), entry3.getValue());
                            linkedHashMap6.put(lVarA2.c(), lVarA2.d());
                        }
                        for (Map.Entry entry4 : linkedHashMap6.entrySet()) {
                            String str2 = (String) entry4.getKey();
                            List list2 = (List) entry4.getValue();
                            com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", " - " + str2 + ": " + list2.size() + ", tids=" + ph5.n0.e0(list2, ",", null, null, 0, null, w5.f231236d, 30, null));
                        }
                    } else if (iIntValue8 != 0) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", "RESTORE nice_fail: " + list.size());
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", " - " + iIntValue8 + ": tids=" + ph5.n0.e0(list, ",", null, null, 0, null, x5.f231240d, 30, null));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", "RESTORE nice_succ: " + list.size());
                        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                        for (Object obj3 : list) {
                            oh5.o oVar6 = (oh5.o) obj3;
                            String str3 = ((Number) oVar6.e()).intValue() + ">>" + ((Number) oVar6.f()).intValue();
                            Object arrayList9 = linkedHashMap7.get(str3);
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                                linkedHashMap7.put(str3, arrayList9);
                            }
                            ((List) arrayList9).add(obj3);
                        }
                        List<Map.Entry> listD03 = ph5.n0.D0(linkedHashMap7.entrySet(), new d6());
                        LinkedHashMap linkedHashMap8 = new LinkedHashMap(ji5.p.b(ph5.b1.c(ph5.d0.q(listD03, 10)), 16));
                        for (Map.Entry entry5 : listD03) {
                            oh5.l lVarA3 = oh5.p.a(entry5.getKey(), entry5.getValue());
                            linkedHashMap8.put(lVarA3.c(), lVarA3.d());
                        }
                        for (Map.Entry entry6 : linkedHashMap8.entrySet()) {
                            String str4 = (String) entry6.getKey();
                            List list3 = (List) entry6.getValue();
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append(" - ");
                            sb7.append(str4);
                            sb7.append(": ");
                            sb7.append(list3.size());
                            sb7.append(", tids=");
                            ArrayList arrayList10 = new ArrayList(ph5.d0.q(list3, 10));
                            Iterator it7 = list3.iterator();
                            while (it7.hasNext()) {
                                arrayList10.add(Integer.valueOf(((Number) ((oh5.o) it7.next()).d()).intValue()));
                            }
                            sb7.append(ph5.n0.e0(arrayList10, ",", null, null, 0, null, null, 62, null));
                            com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", sb7.toString());
                        }
                    }
                }
                List<Map.Entry> listD04 = ph5.n0.D0(linkedHashMap2.entrySet(), new b6());
                LinkedHashMap linkedHashMap9 = new LinkedHashMap(ji5.p.b(ph5.b1.c(ph5.d0.q(listD04, 10)), 16));
                for (Map.Entry entry7 : listD04) {
                    oh5.l lVarA4 = oh5.p.a(entry7.getKey(), entry7.getValue());
                    linkedHashMap9.put(lVarA4.c(), lVarA4.d());
                }
                for (Map.Entry entry8 : linkedHashMap9.entrySet()) {
                    int iIntValue11 = ((Number) entry8.getKey()).intValue();
                    List list4 = (List) entry8.getValue();
                    if (iIntValue11 == -114514) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", "RESTORE policy_skip: " + list4.size());
                        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                        for (Object obj4 : list4) {
                            oh5.o oVar7 = (oh5.o) obj4;
                            int iIntValue12 = ((Number) oVar7.d()).intValue();
                            int iIntValue13 = ((Number) ((oh5.l) oVar7.f()).c()).intValue();
                            Iterator it8 = ((List) f231146f.getValue()).iterator();
                            while (true) {
                                if (it8.hasNext()) {
                                    next2 = it8.next();
                                    if (((Number) ((oh5.o) next2).d()).intValue() == iIntValue12) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            oh5.o oVar8 = (oh5.o) next2;
                            Integer num2 = (oVar8 == null || (lVar = (oh5.l) oVar8.f()) == null) ? null : (Integer) lVar.c();
                            String str5 = iIntValue13 + ">>" + num2 + ">>" + ((Number) ((oh5.l) oVar7.e()).c()).intValue();
                            Object arrayList11 = linkedHashMap10.get(str5);
                            if (arrayList11 == null) {
                                arrayList11 = new ArrayList();
                                linkedHashMap10.put(str5, arrayList11);
                            }
                            ((List) arrayList11).add(obj4);
                        }
                        List<Map.Entry> listD05 = ph5.n0.D0(linkedHashMap10.entrySet(), new f6());
                        LinkedHashMap linkedHashMap11 = new LinkedHashMap(ji5.p.b(ph5.b1.c(ph5.d0.q(listD05, 10)), 16));
                        for (Map.Entry entry9 : listD05) {
                            oh5.l lVarA5 = oh5.p.a(entry9.getKey(), entry9.getValue());
                            linkedHashMap11.put(lVarA5.c(), lVarA5.d());
                        }
                        for (Map.Entry entry10 : linkedHashMap11.entrySet()) {
                            String str6 = (String) entry10.getKey();
                            List list5 = (List) entry10.getValue();
                            com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", " - " + str6 + ": " + list5.size() + ", tids=" + ph5.n0.e0(list5, ",", null, null, 0, null, y5.f231245d, 30, null));
                        }
                    } else if (iIntValue11 != 0) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", "RESTORE policy_fail: " + list4.size());
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", " - " + iIntValue11 + ": tids=" + ph5.n0.e0(list4, ",", null, null, 0, null, z5.f231254d, 30, null));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", "RESTORE policy_succ: " + list4.size());
                        StringBuilder sb8 = new StringBuilder();
                        sb8.append(" - ");
                        sb8.append(iIntValue11);
                        sb8.append(": tids=");
                        ArrayList arrayList12 = new ArrayList(ph5.d0.q(list4, 10));
                        Iterator it9 = list4.iterator();
                        while (it9.hasNext()) {
                            arrayList12.add(Integer.valueOf(((Number) ((oh5.o) it9.next()).d()).intValue()));
                        }
                        sb8.append(ph5.n0.e0(arrayList12, ",", null, null, 0, null, null, 62, null));
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", sb8.toString());
                    }
                }
                List<Map.Entry> listD06 = ph5.n0.D0(linkedHashMap3.entrySet(), new c6());
                LinkedHashMap linkedHashMap12 = new LinkedHashMap(ji5.p.b(ph5.b1.c(ph5.d0.q(listD06, 10)), 16));
                for (Map.Entry entry11 : listD06) {
                    oh5.l lVarA6 = oh5.p.a(entry11.getKey(), entry11.getValue());
                    linkedHashMap12.put(lVarA6.c(), lVarA6.d());
                }
                for (Map.Entry entry12 : linkedHashMap12.entrySet()) {
                    int iIntValue14 = ((Number) entry12.getKey()).intValue();
                    List list6 = (List) entry12.getValue();
                    if (iIntValue14 == -114514) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", "RESTORE affinity_skip: " + list6.size());
                        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
                        for (Object obj5 : list6) {
                            oh5.o oVar9 = (oh5.o) obj5;
                            int iIntValue15 = ((Number) oVar9.d()).intValue();
                            String strB = gh.c.b((boolean[]) oVar9.f());
                            Iterator it10 = f231142b.d().iterator();
                            while (true) {
                                if (it10.hasNext()) {
                                    next = it10.next();
                                    if (((Number) ((oh5.o) next).d()).intValue() == iIntValue15) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            oh5.o oVar10 = (oh5.o) next;
                            String str7 = strB + ">>" + gh.c.b(oVar10 != null ? (boolean[]) oVar10.f() : null) + ">>" + gh.c.b((boolean[]) oVar9.e());
                            Object arrayList13 = linkedHashMap13.get(str7);
                            if (arrayList13 == null) {
                                arrayList13 = new ArrayList();
                                linkedHashMap13.put(str7, arrayList13);
                            }
                            ((List) arrayList13).add(obj5);
                        }
                        List<Map.Entry> listD07 = ph5.n0.D0(linkedHashMap13.entrySet(), new g6());
                        LinkedHashMap linkedHashMap14 = new LinkedHashMap(ji5.p.b(ph5.b1.c(ph5.d0.q(listD07, 10)), 16));
                        for (Map.Entry entry13 : listD07) {
                            oh5.l lVarA7 = oh5.p.a(entry13.getKey(), entry13.getValue());
                            linkedHashMap14.put(lVarA7.c(), lVarA7.d());
                        }
                        for (Map.Entry entry14 : linkedHashMap14.entrySet()) {
                            String str8 = (String) entry14.getKey();
                            List list7 = (List) entry14.getValue();
                            com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", " - " + str8 + ": " + list7.size() + ", tids=" + ph5.n0.e0(list7, ",", null, null, 0, null, u5.f231205d, 30, null));
                        }
                    } else if (iIntValue14 != 0) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", "RESTORE affinity_fail: " + list6.size());
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", " - " + iIntValue14 + ": tids=" + ph5.n0.e0(list6, ",", null, null, 0, null, v5.f231216d, 30, null));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", "RESTORE affinity_succ: " + list6.size());
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(" - ");
                        sb9.append(iIntValue14);
                        sb9.append(": tids=");
                        ArrayList arrayList14 = new ArrayList(ph5.d0.q(list6, 10));
                        Iterator it11 = list6.iterator();
                        while (it11.hasNext()) {
                            arrayList14.add(Integer.valueOf(((Number) ((oh5.o) it11.next()).d()).intValue()));
                        }
                        sb9.append(ph5.n0.e0(arrayList14, ",", null, null, 0, null, null, 62, null));
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.ThreadSchedFeatureService", sb9.toString());
                    }
                }
                p6 p6Var3 = f231142b;
                p6Var3.c().clear();
                ((List) f231146f.getValue()).clear();
                p6Var3.d().clear();
            }
        }
    }
}
