package sr1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import vr1.d;
import wg.t;
import ym5.l;
import zq1.f;

/* loaded from: classes14.dex */
public class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final List f358292a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Map f358293b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final List f358294c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final Map f358295d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public float f358296e;

    /* renamed from: f, reason: collision with root package name */
    public b f358297f;

    public final long a() {
        f fVar = kq1.a.ya().f293567m;
        if (fVar != null) {
            return fVar.f446988l;
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [int] */
    /* JADX WARN: Type inference failed for: r1v35 */
    public void b(long j16, boolean z16, boolean z17) {
        Object obj;
        List list;
        m2.j("Amoeba.StandardEventMonitor", "[onAppIn] time : %d, screenOn : %b, isTaskChange : %b", Long.valueOf(j16), Boolean.valueOf(z16), Boolean.valueOf(z17));
        long j17 = 0;
        boolean z18 = false;
        if (a3.q()) {
            long j18 = r4.G().getLong("data_report_last_app_out_time", 0L);
            HashMap map = new HashMap();
            map.put("in_type", Integer.valueOf(z16 ? 2 : 0));
            map.put("in_time", Long.valueOf(j16));
            map.put("last_app_out_time", Long.valueOf(j18));
            long j19 = j16 - j18;
            if (j19 <= 0) {
                j19 = 0;
            }
            map.put("last_app_out_stay_time", Long.valueOf(j19));
            kq1.a.ya().Jc(j16, "app_in", map);
            d.a().f(j16, "app_in", null, map);
            try {
                this.f358296e = t.k().c().b() / 100.0f;
            } catch (Exception unused) {
            }
            f fVar = kq1.a.ya().f293567m;
            if (fVar != null) {
                fVar.f446988l = j16;
            }
        }
        List list2 = this.f358294c;
        List list3 = this.f358292a;
        if (z17) {
            this.f358297f = null;
            ((ArrayList) list3).clear();
            ((HashMap) this.f358293b).clear();
            ((ArrayList) list2).clear();
            ((HashMap) this.f358295d).clear();
        }
        b bVar = this.f358297f;
        if (bVar != null) {
            bVar.f358288a = j16;
            bVar.f358289b = 0L;
            bVar.f358291d = false;
            HashMap map2 = new HashMap();
            map2.put("in_type", Integer.valueOf(z16 ? 2 : 0));
            map2.put("in_time", Long.valueOf(j16));
            map2.put("app_in_time", Long.valueOf(a()));
            obj = "app_in_time";
            list = list3;
            kq1.a.ya().Nc(j16, "biz_in", this.f358297f.f358290c, map2);
            d.a().f(j16, "biz_in", this.f358297f.f358290c, map2);
        } else {
            obj = "app_in_time";
            list = list3;
        }
        int i16 = 0;
        while (i16 <= ((ArrayList) list).size() - 1) {
            b bVar2 = (b) ((ArrayList) list).get(i16);
            bVar2.f358288a = j16;
            bVar2.f358289b = 0L;
            bVar2.f358291d = z18;
            HashMap map3 = new HashMap();
            map3.put("in_type", Integer.valueOf((int) (z16 ? 2 : z18)));
            map3.put("in_time", Long.valueOf(j16));
            map3.put(obj, Long.valueOf(a()));
            kq1.a.ya().Nc(j16, "session_in", bVar2.f358290c, map3);
            d.a().f(j16, "session_in", bVar2.f358290c, map3);
            i16++;
            z18 = false;
        }
        int i17 = 0;
        while (i17 <= ((ArrayList) list2).size() - 1) {
            b bVar3 = (b) ((ArrayList) list2).get(i17);
            if (bVar3 != null) {
                bVar3.f358288a = j16;
                bVar3.f358289b = j17;
                bVar3.f358291d = false;
                HashMap map4 = new HashMap();
                map4.put("in_type", Integer.valueOf(z16 ? 2 : 0));
                map4.put("in_time", Long.valueOf(j16));
                map4.put(obj, Long.valueOf(a()));
                kq1.a.ya().Nc(j16, "page_in", bVar3.f358290c, map4);
                d.a().f(j16, "page_in", bVar3.f358290c, map4);
            }
            i17++;
            j17 = 0;
        }
    }

    public void c(or1.a aVar, long j16) {
        Map mapD;
        Map map;
        if (aVar == null) {
            return;
        }
        b bVar = this.f358297f;
        if (bVar == null || !aVar.d(bVar.f358290c)) {
            m2.j("Amoeba.StandardEventMonitor", "[onBizIn] page : " + aVar + ", time : " + j16, null);
            f fVar = kq1.a.ya().f293567m;
            if (fVar != null) {
                fVar.m(aVar, "biz_in");
                int iB = br1.a.b(aVar);
                if (iB > 0) {
                    if (kq1.a.ya().f293567m != null && (mapD = fVar.d(fVar.f446996t)) != null && ((HashMap) mapD).size() > 0) {
                        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f446997u;
                        Iterator it = concurrentHashMap.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                map = null;
                                break;
                            }
                            or1.a aVar2 = (or1.a) it.next();
                            if (aVar.d(aVar2)) {
                                map = (Map) concurrentHashMap.get(aVar2);
                                break;
                            }
                        }
                        if (map == null) {
                            map = new HashMap();
                            concurrentHashMap.put(aVar, map);
                        }
                        map.putAll(mapD);
                    }
                    fVar.f446982f = String.format("%s_%d", Integer.valueOf(iB), Long.valueOf(j16));
                    fVar.f446996t = aVar;
                    m2.j("Amoeba.PageContext", "[bizIn] bizId : " + fVar.f446982f, null);
                }
            }
            b bVar2 = new b(this);
            this.f358297f = bVar2;
            bVar2.f358290c = aVar;
            bVar2.f358288a = j16;
            bVar2.f358289b = 0L;
            bVar2.f358291d = false;
            HashMap map2 = new HashMap();
            map2.put("in_type", 1);
            map2.put("in_time", Long.valueOf(j16));
            map2.put("app_in_time", Long.valueOf(a()));
            kq1.a.ya().Nc(j16, "biz_in", aVar, map2);
            d.a().f(j16, "biz_in", aVar, map2);
        }
    }

    public void d(or1.a aVar, long j16) {
        b bVar;
        or1.a aVar2;
        if (aVar == null || (bVar = this.f358297f) == null || !aVar.d(bVar.f358290c)) {
            return;
        }
        m2.j("Amoeba.StandardEventMonitor", "[onBizOut] page : " + aVar + ", time : " + j16, null);
        b bVar2 = this.f358297f;
        long j17 = bVar2.f358288a;
        long j18 = (j16 <= j17 || j17 <= 0) ? 0L : j16 - j17;
        bVar2.f358289b = j18;
        if (j18 > 0 && !bVar2.f358291d) {
            HashMap map = new HashMap();
            map.put("out_type", 1);
            map.put("in_time", Long.valueOf(this.f358297f.f358288a));
            map.put("out_time", Long.valueOf(j16));
            map.put("stay_time", Long.valueOf(this.f358297f.f358289b));
            map.put("app_in_time", Long.valueOf(a()));
            kq1.a.ya().Nc(j16, "biz_out", aVar, map);
            d.a().f(j16, "biz_out", aVar, map);
        }
        this.f358297f.f358291d = true;
        this.f358297f = null;
        f fVar = kq1.a.ya().f293567m;
        if (fVar == null || (aVar2 = fVar.f446996t) == null || !aVar2.d(aVar)) {
            return;
        }
        fVar.f446983g = fVar.f446982f;
        fVar.f446982f = null;
        fVar.f446996t = null;
        m2.j("Amoeba.PageContext", "[bizOut] bizId : null", null);
    }

    public void e(or1.a aVar, long j16, boolean z16) {
        List copyOnWriteArrayList;
        if (aVar == null) {
            return;
        }
        HashMap map = (HashMap) this.f358295d;
        String str = aVar.f321472b;
        if (((b) map.get(str)) != null) {
            return;
        }
        or1.a aVar2 = null;
        m2.j("Amoeba.StandardEventMonitor", "[onPageIn] page : " + aVar + ", isSubPage : " + z16 + ", time : " + j16, null);
        f fVar = kq1.a.ya().f293567m;
        if (fVar != null) {
            if (!z16) {
                fVar.l(aVar, j16);
            } else if (fVar.f446978b != null) {
                fVar.m(aVar, "page_in");
                cr1.b bVarJ = br1.a.j(aVar, true);
                if (bVarJ != null) {
                    bVarJ.f205519p = j16;
                }
                or1.a aVar3 = fVar.f446978b;
                if (aVar3 != null) {
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f446979c;
                    Iterator it = concurrentHashMap.keySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            copyOnWriteArrayList = null;
                            break;
                        }
                        or1.a aVar4 = (or1.a) it.next();
                        if (aVar3.d(aVar4)) {
                            copyOnWriteArrayList = (List) concurrentHashMap.get(aVar4);
                            break;
                        }
                    }
                    if (copyOnWriteArrayList == null) {
                        copyOnWriteArrayList = new CopyOnWriteArrayList();
                        concurrentHashMap.put(aVar3, copyOnWriteArrayList);
                    }
                    Iterator it5 = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            copyOnWriteArrayList.add(aVar);
                            if (br1.a.c(aVar, "page_is_full_subpage", false)) {
                                if (br1.a.k(aVar) > 0) {
                                    ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) fVar.f446980d;
                                    Iterator it6 = concurrentHashMap2.keySet().iterator();
                                    while (true) {
                                        if (!it6.hasNext()) {
                                            break;
                                        }
                                        or1.a aVar5 = (or1.a) it6.next();
                                        if (aVar3.d(aVar5)) {
                                            aVar2 = aVar5;
                                            break;
                                        }
                                    }
                                    if (aVar2 != null) {
                                        concurrentHashMap2.put(aVar2, aVar);
                                    } else {
                                        concurrentHashMap2.put(aVar3, aVar);
                                    }
                                }
                            }
                        } else if (((or1.a) it5.next()).d(aVar)) {
                            break;
                        }
                    }
                }
            }
        }
        b bVar = new b(this);
        bVar.f358290c = aVar;
        bVar.f358288a = j16;
        bVar.f358289b = 0L;
        bVar.f358291d = false;
        map.put(str, bVar);
        ArrayList arrayList = (ArrayList) this.f358294c;
        arrayList.add(bVar);
        int size = arrayList.size();
        if (wr1.a.a() && size > wr1.a.f416786d) {
            wr1.a.f416786d = size;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("5");
            arrayList2.add(String.valueOf(size));
            g0.INSTANCE.l(24504, arrayList2);
        }
        HashMap map2 = new HashMap();
        map2.put("in_type", 1);
        map2.put("in_time", Long.valueOf(j16));
        map2.put("app_in_time", Long.valueOf(a()));
        map2.put("cur_enter_method", aVar.a());
        map2.put("enter_method", bVar.f358290c.b());
        kq1.a.ya().Nc(j16, "page_in", aVar, map2);
        d.a().f(j16, "page_in", aVar, map2);
    }

    public void f(or1.a aVar, long j16, boolean z16) {
        f fVar;
        or1.a aVar2;
        List list;
        if (aVar == null) {
            return;
        }
        Map map = this.f358295d;
        String str = aVar.f321472b;
        b bVar = (b) ((HashMap) map).get(str);
        if (bVar == null) {
            return;
        }
        or1.a aVar3 = null;
        m2.j("Amoeba.StandardEventMonitor", "[onPageOut] page : " + aVar + ", isSubPage : " + z16 + ", time : " + j16, null);
        if (z16 && (fVar = kq1.a.ya().f293567m) != null && (aVar2 = fVar.f446978b) != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f446979c;
            Iterator it = concurrentHashMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    list = null;
                    break;
                }
                or1.a aVar4 = (or1.a) it.next();
                if (aVar2.d(aVar4)) {
                    list = (List) concurrentHashMap.get(aVar4);
                    break;
                }
            }
            if (list != null && list.size() > 0) {
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    or1.a aVar5 = (or1.a) it5.next();
                    if (aVar.d(aVar5)) {
                        aVar3 = aVar5;
                        break;
                    }
                }
                if (aVar3 != null) {
                    list.remove(aVar3);
                }
            }
        }
        long j17 = bVar.f358288a;
        bVar.f358289b = (j16 <= j17 || j17 <= 0) ? 0L : j16 - j17;
        ((HashMap) map).remove(str);
        ((ArrayList) this.f358294c).remove(bVar);
        if (bVar.f358289b > 0 && !bVar.f358291d) {
            HashMap map2 = new HashMap();
            map2.put("out_type", 1);
            map2.put("in_time", Long.valueOf(bVar.f358288a));
            map2.put("out_time", Long.valueOf(j16));
            map2.put("stay_time", Long.valueOf(bVar.f358289b));
            map2.put("app_in_time", Long.valueOf(a()));
            map2.put("cur_enter_method", bVar.f358290c.a());
            map2.put("enter_method", bVar.f358290c.b());
            kq1.a.ya().Nc(j16, "page_out", aVar, map2);
            d.a().f(j16, "page_out", aVar, map2);
        }
        bVar.f358291d = true;
    }

    public void g() {
        this.f358297f = null;
        ((ArrayList) this.f358292a).clear();
        ((HashMap) this.f358293b).clear();
        ((ArrayList) this.f358294c).clear();
        ((HashMap) this.f358295d).clear();
    }

    public void h(or1.a aVar, long j16) {
        String str;
        if (aVar == null) {
            return;
        }
        if (a() == 0) {
            f fVar = kq1.a.ya().f293567m;
            if (fVar != null) {
                fVar.f446988l = j16;
            }
            try {
                this.f358296e = t.k().c().b() / 100.0f;
            } catch (Exception unused) {
            }
        }
        Map map = this.f358293b;
        String str2 = aVar.f321472b;
        if (((b) ((HashMap) map).get(str2)) != null) {
            return;
        }
        m2.j("Amoeba.StandardEventMonitor", "[onSessionIn] page : " + aVar + ", time : " + j16 + ", isMutilTask : " + aVar.f321484n, null);
        f fVar2 = kq1.a.ya().f293567m;
        if (fVar2 != null) {
            String str3 = fVar2.f446987k;
            if (!l.e(str3)) {
                aVar.f321486p = str3;
                aVar.f321485o = str3;
                aVar.f321484n = false;
            }
            fVar2.f446987k = null;
            fVar2.m(aVar, "session_in");
            cr1.b bVarJ = br1.a.j(aVar, true);
            if (bVarJ != null) {
                bVarJ.f205520q = j16;
            }
            String str4 = fVar2.f446984h;
            cr1.b bVarJ2 = br1.a.j(aVar, true);
            if (bVarJ2 != null || l.e(str4)) {
                bVarJ2.f205521r = str4;
            }
            int iK = br1.a.k(aVar);
            if (iK <= 0) {
                Object[] objArr = new Object[2];
                String str5 = aVar.f321473c;
                if (str5 == null) {
                    str5 = "";
                }
                objArr[0] = str5;
                objArr[1] = Long.valueOf(j16);
                str = String.format("%s_%d", objArr);
            } else {
                str = String.format("%d_%d", Integer.valueOf(iK), Long.valueOf(j16));
            }
            StringBuilder sb6 = new StringBuilder("[sessionIn] sessionId : ");
            sb6.append(str);
            sb6.append(", sessionIds count : ");
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) fVar2.f446993q;
            sb6.append(copyOnWriteArrayList.size());
            m2.j("Amoeba.PageContext", sb6.toString(), null);
            if (kq1.a.ya().f293567m != null) {
                fVar2.h(aVar, fVar2.e(fVar2.f446977a));
            }
            ((ConcurrentHashMap) fVar2.f446992p).put(aVar, str);
            copyOnWriteArrayList.add(str);
            boolean zE = l.e(fVar2.f446984h);
            Map map2 = fVar2.f446991o;
            if (zE) {
                ((HashMap) map2).put(str, "0-unknown_view_id");
            } else {
                ((HashMap) map2).put(str, fVar2.f446985i + "-" + fVar2.f446984h);
            }
        }
        b bVar = new b(this);
        bVar.f358290c = aVar;
        bVar.f358288a = j16;
        bVar.f358289b = 0L;
        bVar.f358291d = false;
        ((HashMap) map).put(str2, bVar);
        List list = this.f358292a;
        ((ArrayList) list).add(bVar);
        int size = ((ArrayList) list).size();
        if (wr1.a.a() && size > wr1.a.f416785c) {
            wr1.a.f416785c = size;
            ArrayList arrayList = new ArrayList();
            arrayList.add("4");
            arrayList.add(String.valueOf(size));
            g0.INSTANCE.l(24504, arrayList);
        }
        HashMap map3 = new HashMap();
        map3.put("in_type", 1);
        map3.put("in_time", Long.valueOf(j16));
        map3.put("app_in_time", Long.valueOf(a()));
        map3.put("cur_enter_method", aVar.a());
        map3.put("enter_method", aVar.b());
        kq1.a.ya().Nc(j16, "session_in", aVar, map3);
        d.a().f(j16, "session_in", aVar, map3);
    }

    public void i(or1.a aVar, long j16) {
        if (aVar == null) {
            return;
        }
        Map map = this.f358293b;
        String str = aVar.f321472b;
        b bVar = (b) ((HashMap) map).get(str);
        if (bVar == null) {
            return;
        }
        m2.j("Amoeba.StandardEventMonitor", "[onSessionOut] page : " + aVar + ", time : " + j16, null);
        long j17 = bVar.f358288a;
        bVar.f358289b = (j16 <= j17 || j17 <= 0) ? 0L : j16 - j17;
        ((HashMap) map).remove(str);
        ((ArrayList) this.f358292a).remove(bVar);
        if (bVar.f358289b > 0 && !bVar.f358291d) {
            HashMap map2 = new HashMap();
            map2.put("out_type", 1);
            map2.put("in_time", Long.valueOf(bVar.f358288a));
            map2.put("out_time", Long.valueOf(j16));
            map2.put("stay_time", Long.valueOf(bVar.f358289b));
            map2.put("app_in_time", Long.valueOf(a()));
            map2.put("cur_enter_method", bVar.f358290c.a());
            map2.put("enter_method", bVar.f358290c.b());
            kq1.a.ya().Nc(j16, "session_out", aVar, map2);
            d.a().f(j16, "session_out", aVar, map2);
        }
        bVar.f358291d = true;
        f fVar = kq1.a.ya().f293567m;
        if (fVar != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f446992p;
            for (or1.a aVar2 : concurrentHashMap.keySet()) {
                if (aVar.d(aVar2)) {
                    String str2 = (String) concurrentHashMap.remove(aVar2);
                    if (l.e(str2)) {
                        return;
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) fVar.f446993q;
                    copyOnWriteArrayList.remove(str2);
                    ((HashMap) fVar.f446994r).remove(str2);
                    ((HashMap) fVar.f446991o).remove(str2);
                    m2.j("Amoeba.PageContext", "[sessionOut] sessionId : " + str2 + ", sessionIds count : " + copyOnWriteArrayList.size(), null);
                    return;
                }
            }
        }
    }

    public void j(Map map, List list, long j16) {
        HashMap map2 = new HashMap();
        map2.putAll(map);
        kq1.a.ya().Vc(j16, "view_exp", map2, list);
        d.a().f(j16, "view_exp", null, map2);
    }

    public void k(Map map, List list, long j16) {
        HashMap map2 = new HashMap();
        map2.putAll(map);
        kq1.a.ya().Vc(j16, "view_unexp", map2, list);
        d.a().f(j16, "view_unexp", null, map2);
    }
}
