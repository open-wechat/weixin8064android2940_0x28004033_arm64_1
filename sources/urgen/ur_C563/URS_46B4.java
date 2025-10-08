package urgen.ur_C563;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import f60.x;
import fc3.k0;
import gf5.i0;
import gf5.j0;
import gf5.l0;
import gf5.m0;
import gf5.o0;
import gf5.p0;
import gf5.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.w;
import nq1.e;
import sq1.b;
import sq1.c;
import sq1.d;
import u01.l;
import uq1.k;
import vj.m8;
import x84.f;
import zr1.i;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b#\u0010$J\u008f\u0001\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0007\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u00b3\u0001\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0007\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010 \u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007J\u0012\u0010!\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007J\u0012\u0010\"\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007\u00a8\u0006%"}, d2 = {"Lurgen/ur_C563/URS_46B4;", "", "", "time", "", "eventId", "pageId", "pageName", "", "paramsKeys", "paramsValues", "", "routeType", "routeRule", "", "isBatchReport", "sourcePageId", "sourcePageName", "sourcePageParamsKeys", "sourcePageParamsValues", "Loh5/f0;", "UR_B01C", "(JLjava/lang/String;JLjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;IIZILjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V", "viewId", "curPageId", "curPageName", "curPageParamsKeys", "curPageParamsValues", "UR_40B2", "(JLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;IIZILjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;ILjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V", "", "events", "UR_7420", "UR_D361", "UR_2FD7", "<init>", "()V", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class URS_46B4 {
    public static final URS_46B4 INSTANCE = new URS_46B4();

    private URS_46B4() {
    }

    public static final void UR_2FD7(byte[] bArr) {
        LinkedList linkedList;
        int i16;
        j0 j0Var = bArr != null ? (j0) l.a(bArr, new j0()) : null;
        if (j0Var == null || (linkedList = j0Var.f241149d) == null || linkedList.isEmpty()) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            i0 i0Var = (i0) it.next();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it5 = i0Var.f240832f.iterator();
            while (it5.hasNext()) {
                l0 l0Var = (l0) it5.next();
                String key = l0Var.getKey();
                o.f(key, "getKey(...)");
                String value = l0Var.getValue();
                o.f(value, "getValue(...)");
                linkedHashMap.put(key, value);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (i0Var.b() != null) {
                Iterator it6 = i0Var.b().f241475f.iterator();
                while (it6.hasNext()) {
                    l0 l0Var2 = (l0) it6.next();
                    String key2 = l0Var2.getKey();
                    o.f(key2, "getKey(...)");
                    String value2 = l0Var2.getValue();
                    o.f(value2, "getValue(...)");
                    linkedHashMap2.put(key2, value2);
                }
                linkedHashMap2.put("page_id", Integer.valueOf(i0Var.b().f241473d));
                String strB = i0Var.b().b();
                o.f(strB, "getPageName(...)");
                linkedHashMap2.put("page_name", strB);
                linkedHashMap.put("cur_page", linkedHashMap2);
            }
            if (i0Var.d() != null) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                Iterator it7 = i0Var.d().f241475f.iterator();
                while (it7.hasNext()) {
                    l0 l0Var3 = (l0) it7.next();
                    String key3 = l0Var3.getKey();
                    o.f(key3, "getKey(...)");
                    String value3 = l0Var3.getValue();
                    o.f(value3, "getValue(...)");
                    linkedHashMap3.put(key3, value3);
                }
                linkedHashMap3.put("page_id", Integer.valueOf(i0Var.d().f241473d));
                String strB2 = i0Var.d().b();
                o.f(strB2, "getPageName(...)");
                linkedHashMap3.put("page_name", strB2);
                linkedHashMap2.put("source_page", linkedHashMap3);
            }
            if (i0Var.c() != null) {
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                Iterator it8 = i0Var.c().f241475f.iterator();
                while (it8.hasNext()) {
                    l0 l0Var4 = (l0) it8.next();
                    String key4 = l0Var4.getKey();
                    o.f(key4, "getKey(...)");
                    String value4 = l0Var4.getValue();
                    o.f(value4, "getValue(...)");
                    linkedHashMap4.put(key4, value4);
                }
                linkedHashMap4.put("page_id", Integer.valueOf(i0Var.c().f241473d));
                String strB3 = i0Var.c().b();
                o.f(strB3, "getPageName(...)");
                linkedHashMap4.put("page_name", strB3);
                linkedHashMap2.put("ref_page", linkedHashMap4);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it9 = i0Var.f240833g.iterator();
            while (it9.hasNext()) {
                m0 m0Var = (m0) it9.next();
                d dVar = new d();
                dVar.f357940a = m0Var.f242126d;
                dVar.f357941b = m0Var.f242127e;
                dVar.f357943d = m0Var.f242128f;
                arrayList.add(dVar);
            }
            e eVar = (e) n0.c(e.class);
            long j16 = i0Var.f240830d;
            String str = i0Var.f240837n[2] ? i0Var.f240831e : "";
            k kVar = (k) eVar;
            kVar.getClass();
            if (!TextUtils.isEmpty(str)) {
                m2.j("Amoeba.AmbBridgeService", "[reportCustomEvent] eventId : " + str + ", routeRules : " + arrayList.size(), null);
                Iterator it10 = arrayList.iterator();
                while (it10.hasNext()) {
                    d dVar2 = (d) it10.next();
                    int i17 = dVar2.f357940a;
                    if (i17 == 1 && ((i16 = dVar2.f357941b) == 5 || i16 == 9 || i16 == 999)) {
                        b bVarA = c.a();
                        bVarA.f357928a = j16;
                        bVarA.f357930c = str;
                        bVarA.b(kVar.fa(((f) ((m8) n0.c(m8.class))).ga(dVar2.f357941b), kVar.aa(linkedHashMap), dVar2));
                        bVarA.c(new ArrayList());
                        c cVarA = bVarA.a();
                        cVarA.f357938e.add(dVar2);
                        a.ya().mc(cVarA);
                    } else if (i17 == 1 && dVar2.f357941b == 3) {
                        com.tencent.mm.plugin.datareport.flutter.e.aa().fa(j16, str, kVar.aa(linkedHashMap), dVar2.f357941b, Boolean.valueOf(dVar2.f357943d));
                    } else {
                        b bVarA2 = c.a();
                        bVarA2.f357928a = j16;
                        bVarA2.f357930c = str;
                        bVarA2.b(kVar.aa(linkedHashMap));
                        bVarA2.c(new ArrayList());
                        c cVarA2 = bVarA2.a();
                        cVarA2.f357938e.add(dVar2);
                        a.ya().mc(cVarA2);
                    }
                }
            }
        }
    }

    public static final void UR_40B2(long time, String eventId, String viewId, String[] paramsKeys, String[] paramsValues, int routeType, int routeRule, boolean isBatchReport, int curPageId, String curPageName, String[] curPageParamsKeys, String[] curPageParamsValues, int sourcePageId, String sourcePageName, String[] sourcePageParamsKeys, String[] sourcePageParamsValues) {
        o.g(eventId, "eventId");
        o.g(viewId, "viewId");
        o.g(paramsKeys, "paramsKeys");
        o.g(paramsValues, "paramsValues");
        o.g(curPageName, "curPageName");
        o.g(curPageParamsKeys, "curPageParamsKeys");
        o.g(curPageParamsValues, "curPageParamsValues");
        o.g(sourcePageName, "sourcePageName");
        o.g(sourcePageParamsKeys, "sourcePageParamsKeys");
        o.g(sourcePageParamsValues, "sourcePageParamsValues");
        m2.j("Amoeba.AmbDataReportSDKJavaStatic", "[reportStandardViewEvent] eventId : " + eventId + ", viewId : " + viewId + ", routeType : " + routeType + ", routeRule : " + routeRule, null);
    }

    public static final void UR_7420(byte[] bArr) {
        LinkedList linkedList;
        o0 o0Var = bArr != null ? (o0) l.a(bArr, new o0()) : null;
        if (o0Var == null || (linkedList = o0Var.f242863d) == null || linkedList.isEmpty()) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            gf5.n0 n0Var = (gf5.n0) it.next();
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it5 = n0Var.f242566h.iterator();
            while (it5.hasNext()) {
                l0 l0Var = (l0) it5.next();
                String key = l0Var.getKey();
                o.f(key, "getKey(...)");
                String value = l0Var.getValue();
                o.f(value, "getValue(...)");
                linkedHashMap.put(key, value);
            }
            linkedHashMap.put("page_id", Integer.valueOf(n0Var.f242564f));
            boolean[] zArr = n0Var.f242570o;
            String str = zArr[4] ? n0Var.f242565g : "";
            o.f(str, "getPageName(...)");
            linkedHashMap.put("page_name", str);
            if (n0Var.c() != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator it6 = n0Var.c().f241475f.iterator();
                while (it6.hasNext()) {
                    l0 l0Var2 = (l0) it6.next();
                    String key2 = l0Var2.getKey();
                    o.f(key2, "getKey(...)");
                    String value2 = l0Var2.getValue();
                    o.f(value2, "getValue(...)");
                    linkedHashMap2.put(key2, value2);
                }
                linkedHashMap2.put("page_id", Integer.valueOf(n0Var.c().f241473d));
                String strB = n0Var.c().b();
                o.f(strB, "getPageName(...)");
                linkedHashMap2.put("page_name", strB);
                linkedHashMap.put("source_page", linkedHashMap2);
            }
            if (n0Var.b() != null) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                Iterator it7 = n0Var.b().f241475f.iterator();
                while (it7.hasNext()) {
                    l0 l0Var3 = (l0) it7.next();
                    String key3 = l0Var3.getKey();
                    o.f(key3, "getKey(...)");
                    String value3 = l0Var3.getValue();
                    o.f(value3, "getValue(...)");
                    linkedHashMap3.put(key3, value3);
                }
                linkedHashMap3.put("page_id", Integer.valueOf(n0Var.b().f241473d));
                String strB2 = n0Var.b().b();
                o.f(strB2, "getPageName(...)");
                linkedHashMap3.put("page_name", strB2);
                linkedHashMap.put("ref_page", linkedHashMap3);
            }
            final ArrayList arrayList = new ArrayList();
            Iterator it8 = n0Var.f242567i.iterator();
            while (it8.hasNext()) {
                m0 m0Var = (m0) it8.next();
                d dVar = new d();
                dVar.f357940a = m0Var.f242126d;
                dVar.f357941b = m0Var.f242127e;
                dVar.f357943d = m0Var.f242128f;
                arrayList.add(dVar);
            }
            e eVar = (e) n0.c(e.class);
            final long j16 = n0Var.f242562d;
            final String str2 = zArr[2] ? n0Var.f242563e : "";
            final int i16 = n0Var.f242564f;
            final String str3 = zArr[4] ? n0Var.f242565g : "";
            final k kVar = (k) eVar;
            kVar.getClass();
            if (!TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(str3) || i16 > 0)) {
                m2.j("Amoeba.AmbBridgeService", "[reportStandardPageEvent] pageName : " + str3 + ", pageId : " + i16 + ", eventId : " + str2 + ", routeRules : " + arrayList.size(), null);
                i.b(new Runnable() { // from class: uq1.k$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i17;
                        k kVar2 = kVar;
                        kVar2.getClass();
                        zq1.f fVar = kq1.a.ya().f293567m;
                        String str4 = str2;
                        long j17 = j16;
                        if (fVar != null) {
                            boolean zC = ym5.l.c(str4, "session_in");
                            Map map = kVar2.f374804d;
                            String str5 = str3;
                            if (zC) {
                                StringBuilder sb6 = new StringBuilder();
                                int i18 = i16;
                                sb6.append(i18 > 0 ? String.valueOf(i18) : str5);
                                sb6.append("_");
                                sb6.append(j17);
                                String string = sb6.toString();
                                fVar.i(string);
                                ((HashMap) map).put(str5, string);
                            } else if (ym5.l.c(str4, "session_out")) {
                                String str6 = (String) ((HashMap) map).remove(str5);
                                if (!ym5.l.e(str6)) {
                                    fVar.j(str6);
                                }
                            }
                        }
                        HashMap map2 = new HashMap(kVar2.aa(linkedHashMap));
                        if (ym5.l.c(str4, "biz_out") || ym5.l.c(str4, "session_out") || ym5.l.c(str4, "page_out")) {
                            vr1.d.a().d(str4, j17, map2);
                        }
                        for (sq1.d dVar2 : arrayList) {
                            int i19 = dVar2.f357940a;
                            if (i19 == 1 && ((i17 = dVar2.f357941b) == 5 || i17 == 9 || i17 == 999)) {
                                sq1.b bVarA = sq1.c.a();
                                bVarA.f357928a = j17;
                                bVarA.f357930c = str4;
                                bVarA.b(kVar2.fa(((x84.f) ((m8) n0.c(m8.class))).ga(dVar2.f357941b), map2, dVar2));
                                bVarA.c(new ArrayList());
                                sq1.c cVarA = bVarA.a();
                                cVarA.f357938e.add(dVar2);
                                kq1.a.ya().Mc(cVarA);
                            } else if (i19 == 1 && dVar2.f357941b == 3) {
                                Map map3 = new HashMap(map2);
                                try {
                                    Iterator it9 = ((zq.e) ((zq.c) zq.g.f(w.class)).all()).iterator();
                                    while (true) {
                                        zq.f fVar2 = (zq.f) it9;
                                        if (!fVar2.hasNext()) {
                                            break;
                                        }
                                        zq.q qVar = (zq.q) fVar2.next();
                                        if (qVar.hasKey(Integer.valueOf(dVar2.f357941b))) {
                                            ((k0) ((w) qVar.get())).getClass();
                                            map3 = ((fc3.n0) ((x) n0.c(x.class))).sa(str4, map2);
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                sq1.b bVarA2 = sq1.c.a();
                                bVarA2.f357928a = j17;
                                bVarA2.f357930c = str4;
                                bVarA2.b(map3);
                                bVarA2.c(new ArrayList());
                                sq1.c cVarA2 = bVarA2.a();
                                cVarA2.f357938e.add(dVar2);
                                kq1.a.ya().Mc(cVarA2);
                            } else {
                                sq1.b bVarA3 = sq1.c.a();
                                bVarA3.f357928a = j17;
                                bVarA3.f357930c = str4;
                                bVarA3.b(map2);
                                bVarA3.c(new ArrayList());
                                sq1.c cVarA3 = bVarA3.a();
                                cVarA3.f357938e.add(dVar2);
                                kq1.a.ya().Mc(cVarA3);
                            }
                        }
                    }
                });
            }
        }
    }

    public static final void UR_B01C(long time, String eventId, long pageId, String pageName, String[] paramsKeys, String[] paramsValues, int routeType, int routeRule, boolean isBatchReport, int sourcePageId, String sourcePageName, String[] sourcePageParamsKeys, String[] sourcePageParamsValues) {
        o.g(eventId, "eventId");
        o.g(pageName, "pageName");
        o.g(paramsKeys, "paramsKeys");
        o.g(paramsValues, "paramsValues");
        o.g(sourcePageName, "sourcePageName");
        o.g(sourcePageParamsKeys, "sourcePageParamsKeys");
        o.g(sourcePageParamsValues, "sourcePageParamsValues");
        m2.j("Amoeba.AmbDataReportSDKJavaStatic", "[reportStandardPageEvent] eventId : " + eventId + ", pageId : " + pageId + ", pageName : " + pageName + ", routeType : " + routeType + ", routeRule : " + routeRule, null);
    }

    public static final void UR_D361(byte[] bArr) {
        LinkedList linkedList;
        q0 q0Var = bArr != null ? (q0) l.a(bArr, new q0()) : null;
        if (q0Var == null || (linkedList = q0Var.f243510d) == null || linkedList.isEmpty()) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            p0 p0Var = (p0) it.next();
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it5 = p0Var.f243201g.iterator();
            while (it5.hasNext()) {
                l0 l0Var = (l0) it5.next();
                String key = l0Var.getKey();
                o.f(key, "getKey(...)");
                String value = l0Var.getValue();
                o.f(value, "getValue(...)");
                linkedHashMap.put(key, value);
            }
            boolean[] zArr = p0Var.f243206o;
            String str = zArr[3] ? p0Var.f243200f : "";
            o.f(str, "getViewId(...)");
            linkedHashMap.put("view_id", str);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (p0Var.b() != null) {
                Iterator it6 = p0Var.b().f241475f.iterator();
                while (it6.hasNext()) {
                    l0 l0Var2 = (l0) it6.next();
                    String key2 = l0Var2.getKey();
                    o.f(key2, "getKey(...)");
                    String value2 = l0Var2.getValue();
                    o.f(value2, "getValue(...)");
                    linkedHashMap2.put(key2, value2);
                }
                linkedHashMap2.put("page_id", Integer.valueOf(p0Var.b().f241473d));
                String strB = p0Var.b().b();
                o.f(strB, "getPageName(...)");
                linkedHashMap2.put("page_name", strB);
                linkedHashMap.put("cur_page", linkedHashMap2);
            }
            if (p0Var.d() != null) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                Iterator it7 = p0Var.d().f241475f.iterator();
                while (it7.hasNext()) {
                    l0 l0Var3 = (l0) it7.next();
                    String key3 = l0Var3.getKey();
                    o.f(key3, "getKey(...)");
                    String value3 = l0Var3.getValue();
                    o.f(value3, "getValue(...)");
                    linkedHashMap3.put(key3, value3);
                }
                linkedHashMap3.put("page_id", Integer.valueOf(p0Var.d().f241473d));
                String strB2 = p0Var.d().b();
                o.f(strB2, "getPageName(...)");
                linkedHashMap3.put("page_name", strB2);
                linkedHashMap2.put("source_page", linkedHashMap3);
            }
            if (p0Var.c() != null) {
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                Iterator it8 = p0Var.c().f241475f.iterator();
                while (it8.hasNext()) {
                    l0 l0Var4 = (l0) it8.next();
                    String key4 = l0Var4.getKey();
                    o.f(key4, "getKey(...)");
                    String value4 = l0Var4.getValue();
                    o.f(value4, "getValue(...)");
                    linkedHashMap4.put(key4, value4);
                }
                linkedHashMap4.put("page_id", Integer.valueOf(p0Var.c().f241473d));
                String strB3 = p0Var.c().b();
                o.f(strB3, "getPageName(...)");
                linkedHashMap4.put("page_name", strB3);
                linkedHashMap2.put("ref_page", linkedHashMap4);
            }
            final ArrayList arrayList = new ArrayList();
            Iterator it9 = p0Var.f243202h.iterator();
            while (it9.hasNext()) {
                m0 m0Var = (m0) it9.next();
                d dVar = new d();
                dVar.f357940a = m0Var.f242126d;
                dVar.f357941b = m0Var.f242127e;
                dVar.f357943d = m0Var.f242128f;
                arrayList.add(dVar);
            }
            e eVar = (e) n0.c(e.class);
            final long j16 = p0Var.f243198d;
            final String str2 = zArr[2] ? p0Var.f243199e : "";
            final String str3 = zArr[3] ? p0Var.f243200f : "";
            final k kVar = (k) eVar;
            kVar.getClass();
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                m2.j("Amoeba.AmbBridgeService", "[reportStandardViewEvent] viewId : " + str3 + ", eventId : " + str2 + ", routeRules : " + arrayList.size(), null);
                i.b(new Runnable() { // from class: uq1.k$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i16;
                        zq1.f fVar;
                        k kVar2 = kVar;
                        kVar2.getClass();
                        String str4 = str2;
                        boolean zC = ym5.l.c(str4, "view_clk");
                        long j17 = j16;
                        if (zC && (fVar = kq1.a.ya().f293567m) != null) {
                            fVar.f446984h = str3;
                            fVar.f446985i = j17;
                        }
                        for (sq1.d dVar2 : arrayList) {
                            int i17 = dVar2.f357940a;
                            Map map = linkedHashMap;
                            if (i17 == 1 && ((i16 = dVar2.f357941b) == 5 || i16 == 9 || i16 == 999)) {
                                sq1.b bVarA = sq1.c.a();
                                bVarA.f357928a = j17;
                                bVarA.f357930c = str4;
                                bVarA.b(kVar2.fa(((x84.f) ((m8) n0.c(m8.class))).ga(dVar2.f357941b), kVar2.aa(map), dVar2));
                                bVarA.c(new ArrayList());
                                sq1.c cVarA = bVarA.a();
                                cVarA.f357938e.add(dVar2);
                                kq1.a.ya().Mc(cVarA);
                            } else if (i17 == 1 && dVar2.f357941b == 3) {
                                Map map2 = new HashMap(kVar2.aa(map));
                                try {
                                    Iterator it10 = ((zq.e) ((zq.c) zq.g.f(w.class)).all()).iterator();
                                    while (true) {
                                        zq.f fVar2 = (zq.f) it10;
                                        if (!fVar2.hasNext()) {
                                            break;
                                        }
                                        zq.q qVar = (zq.q) fVar2.next();
                                        if (qVar.hasKey(Integer.valueOf(dVar2.f357941b))) {
                                            ((k0) ((w) qVar.get())).getClass();
                                            map2 = ((fc3.n0) ((x) n0.c(x.class))).sa(str4, map2);
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                sq1.b bVarA2 = sq1.c.a();
                                bVarA2.f357928a = j17;
                                bVarA2.f357930c = str4;
                                bVarA2.b(map2);
                                bVarA2.c(new ArrayList());
                                sq1.c cVarA2 = bVarA2.a();
                                cVarA2.f357938e.add(dVar2);
                                kq1.a.ya().Mc(cVarA2);
                            } else {
                                sq1.b bVarA3 = sq1.c.a();
                                bVarA3.f357928a = j17;
                                bVarA3.f357930c = str4;
                                bVarA3.b(kVar2.aa(map));
                                bVarA3.c(new ArrayList());
                                sq1.c cVarA3 = bVarA3.a();
                                cVarA3.f357938e.add(dVar2);
                                kq1.a.ya().Mc(cVarA3);
                            }
                        }
                    }
                });
            }
        }
    }
}
