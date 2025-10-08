package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.vfs.b2;
import com.tencent.mm.vfs.k6;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.FutureTask;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class g1 implements Runnable {

    /* renamed from: e */
    public static final a1 f271519e = new a1(null);

    /* renamed from: f */
    public static final List f271520f = ph5.c0.i("CheckResUpdate", "XWebEngine");

    /* renamed from: g */
    public static final List f271521g = ph5.c0.i("image2", "video", "voice2", "attachment", "record", "Download");

    /* renamed from: h */
    public static long f271522h;

    /* renamed from: d */
    public final int f271523d;

    public g1(int i16) {
        this.f271523d = i16;
    }

    public final void a(HashMap map, String str, long j16) {
        if (str == null) {
            str = "null";
        }
        if (!map.containsKey(str)) {
            map.put(str, Long.valueOf(j16));
            return;
        }
        Object obj = map.get(str);
        kotlin.jvm.internal.o.d(obj);
        map.put(str, Long.valueOf(((Number) obj).longValue() + j16));
    }

    public final int b(int i16, boolean z16) {
        if ((65536 & i16) != 0) {
            return 0;
        }
        if (z16 && (1073741824 & i16) != 0) {
            return 0;
        }
        if ((i16 & 4096) != 0) {
            return 2;
        }
        int i17 = i16 & 4095;
        return (i17 == 1 || i17 == 12 || i17 == 13) ? 0 : 1;
    }

    public final String c(Map map) {
        try {
            String string = new JSONObject(ph5.c1.q(map)).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return wk5.i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            m2.n("MicroMsg.ReportStorageDetailedTask", e16, "json error", new Object[0]);
            return e16.getMessage();
        }
    }

    public final FutureTask d(HashMap map) {
        return new FutureTask(new c1(this, map));
    }

    public final FutureTask e(HashMap map) {
        return new FutureTask(new d1(this, map));
    }

    public final boolean f() {
        if (vs4.c.a()) {
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_clean_ui_report_storage_details_c2c_details", "0", false, true));
    }

    public final boolean g() {
        if (vs4.c.a()) {
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_clean_ui_report_storage_details_c2c_scan", "0", false, true));
    }

    public final boolean h() {
        if (vs4.c.a()) {
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_clean_ui_report_storage_details_cache_other", "0", false, true));
    }

    public final Map i(HashMap map) {
        return ph5.c1.o(ph5.n0.D0(ph5.e1.t(map), new f1()));
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        String str3;
        long jH0;
        long jH02;
        long j16;
        Map mapI;
        Map mapI2;
        Map mapI3;
        Map mapI4;
        Map mapI5;
        long j17;
        long jP;
        ql3.f fVar;
        Object[] objArr;
        HashMap map;
        boolean z16;
        boolean z17;
        boolean z18;
        HashMap map2;
        long j18;
        HashMap map3;
        int i16;
        String str4;
        String str5 = "<get-values>(...)";
        try {
            long jP2 = r4.G().p("ReportStorageDetailedTask_Time", 0L);
            boolean zA = v9.a();
            long jCurrentTimeMillis = System.currentTimeMillis() - jP2;
            m2.i("MicroMsg.ReportStorageDetailedTask", "CleanWxTaskLite, lastTime = " + jP2 + ", debugEnv = " + zA);
            if (zA || jCurrentTimeMillis >= 86400000) {
                m2.i("MicroMsg.ReportStorageDetailedTask", "CleanWxTaskLite task start");
                boolean zG = g();
                boolean zF = f();
                boolean zH = h();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(zG);
                sb6.append('/');
                sb6.append(zF);
                sb6.append('/');
                sb6.append(zH);
                String string = sb6.toString();
                boolean z19 = m2.g() == 1;
                boolean z26 = zA && z19;
                m2.i("MicroMsg.ReportStorageDetailedTask", "debugLogLevel = " + z19 + ", debugLogLevel = " + z19 + ", printLog = " + z26 + ", willScanC2CDir = " + zG + ", willScanC2CDirDetail = " + zF + ", willScanCacheOther = " + zH);
                ql3.f.INSTANCE.c(25464, Integer.valueOf(this.f271523d), -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, "", "", "", "", "", "", string);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                b0.f271490i.b();
                b2.g(System.currentTimeMillis());
                HashMap map4 = new HashMap();
                HashMap map5 = new HashMap();
                HashMap map6 = new HashMap();
                HashMap map7 = new HashMap();
                HashMap map8 = new HashMap();
                e1 e1Var = new e1();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (zG) {
                    Iterator it = f271521g.iterator();
                    while (it.hasNext()) {
                        Iterator it5 = it;
                        String str6 = (String) it.next();
                        String str7 = string;
                        if (!kotlin.jvm.internal.o.b(str6, "image2")) {
                            str4 = str5;
                            if (!kotlin.jvm.internal.o.b(str6, "video")) {
                                linkedHashMap.put(str6, new FutureTask(new b1(str6)));
                            } else if (zF) {
                                linkedHashMap.put(str6, e(map5));
                            } else {
                                linkedHashMap.put(str6, new FutureTask(new b1(str6)));
                            }
                        } else if (zF) {
                            linkedHashMap.put(str6, d(map5));
                            str4 = str5;
                        } else {
                            str4 = str5;
                            linkedHashMap.put(str6, new FutureTask(new b1(str6)));
                        }
                        string = str7;
                        it = it5;
                        str5 = str4;
                    }
                    str2 = str5;
                    str3 = string;
                    for (Iterator it6 = linkedHashMap.entrySet().iterator(); it6.hasNext(); it6 = it6) {
                        Map.Entry entry = (Map.Entry) it6.next();
                        String str8 = (String) entry.getKey();
                        ((rd5.t0) rd5.t0.f344539d).h((FutureTask) entry.getValue(), str8 + "-Scan-Task");
                    }
                } else {
                    str2 = "<get-values>(...)";
                    str3 = string;
                }
                List listA = f271519e.a();
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                long jLongValue = ((Number) listA.get(4)).longValue();
                m2.i("MicroMsg.ReportStorageDetailedTask", "specialSize = " + jLongValue);
                Iterator it7 = ((j65.b) b2.e(true, e1Var)).iterator();
                long j19 = 0;
                while (true) {
                    j65.c cVar = (j65.c) it7;
                    Iterator it8 = it7;
                    if (!cVar.hasNext()) {
                        break;
                    }
                    k6 k6Var = (k6) cVar.next();
                    String strB = k6Var.b();
                    HashMap map9 = map5;
                    int iC = k6Var.c();
                    LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    long j26 = jLongValue;
                    long j27 = k6Var.a().f199920d;
                    int iB = b(iC, k6Var.a().f199922f);
                    HashMap map10 = map6;
                    HashMap map11 = map4;
                    if (z26) {
                        z16 = z26;
                        StringBuilder sb7 = new StringBuilder();
                        map = map8;
                        sb7.append("fsName = ");
                        sb7.append(strB);
                        sb7.append(", tag = ");
                        sb7.append(iC);
                        sb7.append(", path = ");
                        sb7.append(k6Var.a().f199917a);
                        sb7.append(", size = ");
                        sb7.append(j27);
                        sb7.append(", cleanLevel = ");
                        sb7.append(iB);
                        m2.i("MicroMsg.ReportStorageDetailedTask", sb7.toString());
                    } else {
                        map = map8;
                        z16 = z26;
                    }
                    if (iB > 0) {
                        a(map7, strB, j27);
                        if (zA || zH) {
                            List listI = ph5.c0.i(0, 2, 3, 16);
                            int i17 = iC & 4095;
                            if (i17 >= 21) {
                                z17 = zA;
                                i16 = 0;
                            } else {
                                i16 = i17;
                                z17 = zA;
                            }
                            StringBuilder sb8 = new StringBuilder();
                            z18 = zH;
                            sb8.append("cache other fsName = ");
                            sb8.append(strB);
                            sb8.append(", tag = ");
                            sb8.append(iC);
                            sb8.append(", path = ");
                            sb8.append(k6Var.a().f199917a);
                            sb8.append(", size = ");
                            sb8.append(j27);
                            sb8.append(", category = ");
                            sb8.append(i17);
                            sb8.append(", idx = ");
                            sb8.append(i16);
                            m2.i("MicroMsg.ReportStorageDetailedTask", sb8.toString());
                            if (listI.contains(Integer.valueOf(i16))) {
                                map8 = map;
                                a(map8, strB, j27);
                            } else {
                                map8 = map;
                            }
                            map2 = map11;
                        } else {
                            z17 = zA;
                            z18 = zH;
                            map2 = map11;
                            map8 = map;
                        }
                    } else {
                        z17 = zA;
                        z18 = zH;
                        map8 = map;
                        String name = k6Var.a().f199918b;
                        kotlin.jvm.internal.o.f(name, "name");
                        if (wk5.i0.x(name, "EnMicroMsg.db", false, 2, null)) {
                            map2 = map11;
                            a(map2, "main_db", j27);
                        } else {
                            map2 = map11;
                            if (wk5.i0.x(name, "FTS5IndexMicroMsg_encrypt.db", false, 2, null)) {
                                a(map2, "fts_db", j27);
                            } else if (wk5.i0.x(name, "WxFileIndex.db", false, 2, null)) {
                                a(map2, "index_db", j27);
                            } else {
                                if (k6Var.a().f199922f) {
                                    j18 = j19;
                                    map3 = map10;
                                    a(map3, "dir_size", j27);
                                } else {
                                    if (wk5.i0.m(name, ".db", false, 2, null)) {
                                        map3 = map10;
                                        a(map3, name, j27);
                                    } else {
                                        map3 = map10;
                                        if (j26 <= 0 || !ph5.n0.M(f271520f, strB)) {
                                            long j28 = j19;
                                            j19 = kotlin.jvm.internal.o.b(strB, ShareConstants.PATCH_DIRECTORY_NAME) ? j28 + j27 : j28;
                                            a(map3, strB, j27);
                                            map4 = map2;
                                            map6 = map3;
                                            it7 = it8;
                                            map5 = map9;
                                            linkedHashMap2 = linkedHashMap3;
                                            z26 = z16;
                                            zA = z17;
                                            zH = z18;
                                            jLongValue = j26;
                                        } else {
                                            m2.i("MicroMsg.ReportStorageDetailedTask", "specialSize, name = " + name + ", size = " + j27);
                                        }
                                    }
                                    j18 = j19;
                                }
                                map4 = map2;
                                map6 = map3;
                                j19 = j18;
                                it7 = it8;
                                map5 = map9;
                                linkedHashMap2 = linkedHashMap3;
                                z26 = z16;
                                zA = z17;
                                zH = z18;
                                jLongValue = j26;
                            }
                        }
                    }
                    j18 = j19;
                    map3 = map10;
                    map4 = map2;
                    map6 = map3;
                    j19 = j18;
                    it7 = it8;
                    map5 = map9;
                    linkedHashMap2 = linkedHashMap3;
                    z26 = z16;
                    zA = z17;
                    zH = z18;
                    jLongValue = j26;
                }
                long j29 = jLongValue;
                LinkedHashMap linkedHashMap4 = linkedHashMap2;
                HashMap map12 = map6;
                HashMap map13 = map5;
                long j36 = j19;
                HashMap map14 = map4;
                for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                    String str9 = (String) entry2.getKey();
                    Object obj = ((FutureTask) entry2.getValue()).get();
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    a(map14, str9, ((Number) obj).longValue());
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                m2.i("MicroMsg.ReportStorageDetailedTask", "scan done duration = " + jCurrentTimeMillis3);
                Collection collectionValues = map7.values();
                String str10 = str2;
                kotlin.jvm.internal.o.f(collectionValues, str10);
                long jH03 = ph5.n0.H0(collectionValues);
                Collection collectionValues2 = map14.values();
                kotlin.jvm.internal.o.f(collectionValues2, str10);
                long jH04 = ph5.n0.H0(collectionValues2);
                Collection collectionValues3 = map12.values();
                kotlin.jvm.internal.o.f(collectionValues3, str10);
                try {
                    jH0 = ph5.n0.H0(collectionValues3);
                    try {
                        Collection collectionValues4 = map8.values();
                        kotlin.jvm.internal.o.f(collectionValues4, str10);
                        jH02 = ph5.n0.H0(collectionValues4);
                        j16 = jH03 + jH04 + jH0;
                        mapI = i(map7);
                        mapI2 = i(map14);
                        mapI3 = i(map13);
                        mapI4 = i(map12);
                        mapI5 = i(map8);
                        j17 = jH0 - j36;
                        StringBuilder sb9 = new StringBuilder();
                        try {
                            sb9.append("onDone cacheSizeMap = ");
                            sb9.append(mapI);
                            sb9.append(", size = ");
                            sb9.append(jH03);
                            try {
                                m2.i("MicroMsg.ReportStorageDetailedTask", sb9.toString());
                                m2.i("MicroMsg.ReportStorageDetailedTask", "onDone chattingSizeMap = " + mapI2 + ", size = " + jH04);
                                StringBuilder sb10 = new StringBuilder();
                                sb10.append("onDone sortedChattingDetailMap = ");
                                sb10.append(mapI3);
                                m2.i("MicroMsg.ReportStorageDetailedTask", sb10.toString());
                                m2.i("MicroMsg.ReportStorageDetailedTask", "onDone otherSizeMap = " + mapI4 + ", size = " + jH0 + ", tinkerSize = " + j36 + ", otherSizeWithoutTinker = " + j17);
                                StringBuilder sb11 = new StringBuilder();
                                sb11.append("onDone sortedCacheOtherMap = ");
                                sb11.append(mapI5);
                                sb11.append(", size = ");
                                sb11.append(jH02);
                                m2.i("MicroMsg.ReportStorageDetailedTask", sb11.toString());
                                m2.i("MicroMsg.ReportStorageDetailedTask", "onDone, totalSize = " + j16);
                                m2.i("MicroMsg.ReportStorageDetailedTask", "onDone accDetailedInfo = " + listA);
                                m2.i("MicroMsg.ReportStorageDetailedTask", "accDetailedInfo = " + ph5.n0.e0(listA, null, null, null, 0, null, null, 63, null));
                                try {
                                    jP = r4.G().p("report_freelist_daily_EnMicroMsg", -1L);
                                    fVar = ql3.f.INSTANCE;
                                    objArr = new Object[22];
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                str = "MicroMsg.ReportStorageDetailedTask";
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            str = "MicroMsg.ReportStorageDetailedTask";
                            m2.d(str, "report error t = " + th.getMessage());
                        }
                    } catch (Throwable th9) {
                        th = th9;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    str = "MicroMsg.ReportStorageDetailedTask";
                }
                try {
                    objArr[0] = Integer.valueOf(this.f271523d);
                    objArr[1] = Long.valueOf(jCurrentTimeMillis3);
                    objArr[2] = Long.valueOf(j16);
                    objArr[3] = Long.valueOf(jH04);
                    objArr[4] = Long.valueOf(jH0);
                    objArr[5] = listA.get(0);
                    objArr[6] = listA.get(1);
                    objArr[7] = listA.get(2);
                    objArr[8] = listA.get(3);
                    objArr[9] = Long.valueOf(jP);
                    objArr[10] = Long.valueOf(jH03);
                    objArr[11] = Long.valueOf(j29);
                    objArr[12] = c(mapI);
                    objArr[13] = c(mapI2);
                    objArr[14] = c(mapI4);
                    objArr[15] = c(mapI3);
                    objArr[16] = c(mapI5);
                    objArr[17] = str3;
                    objArr[18] = "";
                    objArr[19] = "";
                    objArr[20] = Long.valueOf(j17);
                    objArr[21] = Long.valueOf(jH02);
                    fVar.c(25464, objArr);
                    r4.G().y("ReportStorageDetailedTask_Time", System.currentTimeMillis());
                    r4.G().C("ReportStorageDetailedTask_TO_RUN", false);
                    Object obj2 = map12.get("mmkv");
                    if (obj2 == null) {
                        obj2 = 0L;
                    }
                    if (((Number) obj2).longValue() >= 150000000) {
                        StringBuilder sb12 = new StringBuilder();
                        sb12.append("onDone mmkvTooLarge, size=");
                        Object obj3 = map12.get("mmkv");
                        if (obj3 == null) {
                            obj3 = 0L;
                        }
                        sb12.append(((Number) obj3).longValue());
                        str = "MicroMsg.ReportStorageDetailedTask";
                        try {
                            m2.i(str, sb12.toString());
                            List<oh5.l> listT = ph5.e1.t(map12);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap(ji5.p.b(ph5.b1.c(ph5.d0.q(listT, 10)), 16));
                            for (oh5.l lVar : listT) {
                                Object objC = lVar.c();
                                Object objD = lVar.d();
                                kotlin.jvm.internal.o.e(objD, "null cannot be cast to non-null type kotlin.Any");
                                linkedHashMap5.put(objC, objD);
                            }
                            String[] strArr = new String[2];
                            strArr[0] = "mmkvTooLarge";
                            Object obj4 = map12.get("mmkv");
                            if (obj4 == null) {
                                obj4 = 0L;
                            }
                            strArr[1] = String.valueOf(((Number) obj4).longValue());
                            zn.b.a("errMmkvSize", null, linkedHashMap5, strArr);
                        } catch (Throwable th11) {
                            th = th11;
                            m2.d(str, "report error t = " + th.getMessage());
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    str = "MicroMsg.ReportStorageDetailedTask";
                    m2.d(str, "report error t = " + th.getMessage());
                }
            }
        } catch (Throwable th13) {
            th = th13;
            str = "MicroMsg.ReportStorageDetailedTask";
        }
    }
}
