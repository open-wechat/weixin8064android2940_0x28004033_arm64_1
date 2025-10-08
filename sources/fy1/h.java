package fy1;

import android.text.TextUtils;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.bk;
import wq4.es4;
import wq4.fu3;
import wq4.ks4;
import wq4.pm6;
import wq4.qm6;
import wq4.rm3;
import wq4.ro5;
import wq4.sm3;
import wq4.tm3;
import wq4.um3;
import wq4.vo5;

/* loaded from: classes14.dex */
public abstract class h {
    public static void a(um3 um3Var, sm3 sm3Var) {
        ks4 ks4Var;
        es4 es4Var;
        boolean z16;
        es4 es4Var2;
        ks4 ks4Var2;
        m2.j("HABBYGE-MALI.HellSessionReportUtil", "adjustSession", null);
        Iterator it = um3Var.f411767f.iterator();
        ks4 ks4Var3 = null;
        loop0: while (true) {
            ks4Var = ks4Var3;
            while (it.hasNext()) {
                ks4Var2 = (ks4) it.next();
                if (ks4Var2 != null) {
                    if (ks4Var3 == null) {
                        break;
                    }
                    if (ks4Var2.f403412i < ks4Var3.f403412i) {
                        ks4Var3 = ks4Var2;
                    }
                    if (ks4Var2.f403413m > ks4Var.f403413m) {
                        ks4Var = ks4Var2;
                    }
                }
            }
            ks4Var3 = ks4Var2;
        }
        Iterator it5 = um3Var.f411769h.iterator();
        es4 es4Var3 = null;
        loop2: while (true) {
            es4Var = es4Var3;
            while (it5.hasNext()) {
                es4Var2 = (es4) it5.next();
                if (es4Var2 != null) {
                    if (es4Var3 == null) {
                        break;
                    }
                    if (es4Var2.f398478g < es4Var3.f398478g) {
                        es4Var3 = es4Var2;
                    }
                    if (es4Var2.f398479h > es4Var.f398479h) {
                        es4Var = es4Var2;
                    }
                }
            }
            es4Var3 = es4Var2;
        }
        if (ks4Var3 == null) {
            if (es4Var3 == null) {
                return;
            }
            z16 = es4Var3.f398481m.equals(sm3Var.f410011d) && es4Var3.f398478g == sm3Var.f410012e;
            es4Var3.f398478g = um3Var.f411765d;
            if (z16) {
                m2.j("HABBYGE-MALI.HellSessionReportUtil", " adjustSession same page TRUE !!!", null);
                sm3Var.f410012e = es4Var3.f398478g;
            } else {
                m2.e("HABBYGE-MALI.HellSessionReportUtil", " adjustSession same page FALSE !!!", null);
            }
        } else if (es4Var3 != null && es4Var3.f398478g < ks4Var3.f403412i) {
            z16 = es4Var3.f398481m.equals(sm3Var.f410011d) && es4Var3.f398478g == sm3Var.f410012e;
            es4Var3.f398478g = um3Var.f411765d;
            if (z16) {
                m2.j("HABBYGE-MALI.HellSessionReportUtil", " adjustSession same page TRUE !!!", null);
                sm3Var.f410012e = es4Var3.f398478g;
            } else {
                m2.e("HABBYGE-MALI.HellSessionReportUtil", " adjustSession same page FALSE !!!", null);
            }
        } else {
            ks4Var3.f403412i = um3Var.f411765d;
        }
        if (ks4Var == null) {
            if (es4Var != null) {
                es4Var.f398479h = um3Var.f411766e;
            }
        } else if (es4Var == null) {
            ks4Var.f403413m = um3Var.f411766e;
        } else if (es4Var.f398479h > ks4Var.f403413m) {
            es4Var.f398479h = um3Var.f411766e;
        } else {
            ks4Var.f403413m = um3Var.f411766e;
        }
    }

    public static void b(JSONObject jSONObject, sm3 sm3Var, boolean z16, long j16) {
        String strD;
        LinkedList<tm3> linkedList = z16 ? sm3Var.f410017m : sm3Var.f410015h;
        JSONArray jSONArray = new JSONArray();
        if (linkedList.isEmpty()) {
            jSONObject.put("businessParam", jSONArray);
            e(sm3Var.f410011d, z16, j16);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (tm3 tm3Var : linkedList) {
            if (tm3Var != null && !TextUtils.isEmpty(tm3Var.f410867f)) {
                arrayList.add(tm3Var.f410867f);
            }
        }
        int i16 = 0;
        for (tm3 tm3Var2 : linkedList) {
            if (tm3Var2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                String str = tm3Var2.f410866e;
                if (str == null) {
                    str = "";
                }
                jSONObject2.put("dataPath", str);
                String str2 = tm3Var2.f410865d;
                jSONObject2.put("value", str2 != null ? str2 : "");
                if (TextUtils.isEmpty(tm3Var2.f410867f)) {
                    do {
                        i16++;
                        strD = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.d(sm3Var.f410012e, i16);
                    } while (arrayList.contains(strD));
                    arrayList.add(strD);
                } else {
                    strD = tm3Var2.f410867f;
                }
                jSONObject2.put("businessId", strD);
                m2.j("HABBYGE-MALI.HellSessionReportUtil", "handleSessionPageDetailParams, bizId, %s", strD);
                jSONArray.put(jSONObject2);
            }
        }
        if (!z16) {
            k.a(j16, jSONArray.length() > 0 ? 0 : 1);
        }
        jSONObject.put("businessParam", jSONArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, org.json.JSONObject] */
    public static void c(JSONObject jSONObject, sm3 sm3Var, long j16) {
        Object obj;
        Iterator it;
        String str;
        if (sm3Var.f410018n.isEmpty()) {
            g(sm3Var.f410011d, j16);
            return;
        }
        ?? jSONArray = new JSONArray();
        Iterator it5 = sm3Var.f410018n.iterator();
        while (it5.hasNext()) {
            pm6 pm6Var = (pm6) it5.next();
            if (pm6Var != null && !pm6Var.f407515t) {
                ?? jSONObject2 = new JSONObject();
                jSONObject2.put("viewId", pm6Var.f407503e);
                jSONObject2.put("type", pm6Var.f407516u);
                jSONObject2.put("action", pm6Var.f407507i);
                jSONObject2.put(AppMeasurement.Param.TIMESTAMP, pm6Var.f407510o);
                LinkedList linkedList = pm6Var.f407513r;
                if (linkedList.isEmpty()) {
                    obj = jSONArray;
                    it = it5;
                    f(pm6Var.f407503e, sm3Var.f410011d, j16);
                } else {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it6 = linkedList.iterator();
                    while (it6.hasNext()) {
                        bk bkVar = (bk) it6.next();
                        if (bkVar != null && bkVar.f395620d == j16) {
                            Iterator it7 = bkVar.f395621e.iterator();
                            while (it7.hasNext()) {
                                tm3 tm3Var = (tm3) it7.next();
                                if (tm3Var != null && (str = tm3Var.f410866e) != null) {
                                    Iterator it8 = pm6Var.f407514s.iterator();
                                    boolean z16 = false;
                                    Object obj2 = jSONArray;
                                    while (it8.hasNext()) {
                                        fu3 fu3Var = (fu3) it8.next();
                                        Object obj3 = obj2;
                                        Iterator it9 = it5;
                                        if (fu3Var != null && fu3Var.f399382d == j16) {
                                            Iterator it10 = fu3Var.f399383e.iterator();
                                            while (true) {
                                                if (it10.hasNext()) {
                                                    String str2 = (String) it10.next();
                                                    if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                                                        z16 = true;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        obj2 = obj3;
                                        it5 = it9;
                                    }
                                    Object obj4 = obj2;
                                    Iterator it11 = it5;
                                    if (z16) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("dataPath", tm3Var.f410866e);
                                        jSONObject3.put("value", tm3Var.f410865d);
                                        jSONArray2.put(jSONObject3);
                                    }
                                    jSONArray = obj4;
                                    it5 = it11;
                                }
                            }
                        }
                    }
                    obj = jSONArray;
                    it = it5;
                    if (jSONArray2.length() > 0) {
                        jSONObject2.put("businessParam", jSONArray2);
                        k.a(j16, 4);
                    } else {
                        k.a(j16, 5);
                    }
                }
                jSONArray = obj;
                jSONArray.put(jSONObject2);
                it5 = it;
            }
        }
        k.a(j16, jSONArray.length() > 0 ? 2 : 3);
        jSONObject.put("viewOp", jSONArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x063e A[Catch: Exception -> 0x0711, TryCatch #21 {Exception -> 0x0711, blocks: (B:262:0x05bd, B:266:0x05c9, B:272:0x05f0, B:274:0x0604, B:278:0x0626, B:279:0x0638, B:281:0x063e, B:284:0x064d, B:286:0x0653, B:288:0x065b, B:290:0x0661, B:291:0x0665, B:293:0x066d), top: B:519:0x05bd }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06b5 A[Catch: Exception -> 0x070f, LOOP:5: B:305:0x06af->B:307:0x06b5, LOOP_END, TryCatch #12 {Exception -> 0x070f, blocks: (B:295:0x0672, B:299:0x0682, B:300:0x0693, B:302:0x069b, B:304:0x06a1, B:305:0x06af, B:307:0x06b5, B:308:0x06c3, B:311:0x06d1, B:313:0x06d9), top: B:501:0x0672 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x06d1 A[Catch: Exception -> 0x070f, TryCatch #12 {Exception -> 0x070f, blocks: (B:295:0x0672, B:299:0x0682, B:300:0x0693, B:302:0x069b, B:304:0x06a1, B:305:0x06af, B:307:0x06b5, B:308:0x06c3, B:311:0x06d1, B:313:0x06d9), top: B:501:0x0672 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x09b8 A[PHI: r3
  0x09b8: PHI (r3v9 java.lang.String) = (r3v8 java.lang.String), (r3v14 java.lang.String), (r3v14 java.lang.String), (r3v14 java.lang.String) binds: [B:471:0x09aa, B:458:0x096b, B:460:0x0971, B:469:0x099b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:476:0x09c0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x056b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:573:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:575:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v21, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v75, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r10v49 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(wq4.um3 r27, wq4.rm3 r28, wq4.ks4 r29) {
        /*
            Method dump skipped, instructions count: 2513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fy1.h.d(wq4.um3, wq4.rm3, wq4.ks4):void");
    }

    public static void e(String str, boolean z16, long j16) {
        vo5 vo5VarB;
        ro5 ro5Var;
        if (z16 || (vo5VarB = com.tencent.mm.plugin.expt.hellhound.ext.session.config.e.a().b(j16)) == null) {
            return;
        }
        Iterator it = vo5VarB.f412694f.iterator();
        boolean z17 = false;
        while (it.hasNext() && ((ro5Var = (ro5) it.next()) == null || !str.equals(fx1.b.h(ro5Var.f409206d)) || (!ro5Var.f409207e.isEmpty()))) {
        }
        if (z17) {
            k.a(j16, 1);
        }
    }

    public static void f(String str, String str2, long j16) {
        boolean z16;
        vo5 vo5VarB = com.tencent.mm.plugin.expt.hellhound.ext.session.config.e.a().b(j16);
        if (vo5VarB != null) {
            Iterator it = vo5VarB.f412694f.iterator();
            boolean z17 = false;
            while (it.hasNext()) {
                ro5 ro5Var = (ro5) it.next();
                if (ro5Var != null && str2.equals(fx1.b.h(ro5Var.f409206d))) {
                    Iterator it5 = ro5Var.f409208f.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z16 = false;
                            break;
                        }
                        qm6 qm6Var = (qm6) it5.next();
                        if (qm6Var != null && str.equals(qm6Var.f408400i)) {
                            z16 = true;
                            z17 = !qm6Var.f408399h.isEmpty();
                            break;
                        }
                    }
                    if (z16) {
                        break;
                    }
                }
            }
            if (z17) {
                k.a(j16, 5);
            }
        }
    }

    public static void g(String str, long j16) {
        ro5 ro5Var;
        vo5 vo5VarB = com.tencent.mm.plugin.expt.hellhound.ext.session.config.e.a().b(j16);
        if (vo5VarB != null) {
            Iterator it = vo5VarB.f412694f.iterator();
            boolean z16 = false;
            while (it.hasNext() && ((ro5Var = (ro5) it.next()) == null || !str.equals(fx1.b.h(ro5Var.f409206d)) || (!ro5Var.f409208f.isEmpty()))) {
            }
            if (z16) {
                k.a(j16, 3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(wq4.um3 r25, wq4.rm3 r26, wq4.ks4 r27) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1955
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fy1.h.h(wq4.um3, wq4.rm3, wq4.ks4):void");
    }

    public static void i(rm3 rm3Var, um3 um3Var, boolean z16) {
        int i16;
        sm3 sm3Var;
        sm3 sm3Var2;
        Collections.sort(rm3Var.f409171d, new g());
        Map mapJ = j(rm3Var);
        Iterator it = um3Var.f411767f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ks4 ks4Var = (ks4) it.next();
            List list = (List) ((HashMap) mapJ).get(ks4Var.f403407d);
            if (list != null && !list.isEmpty()) {
                ((sm3) list.get(0)).f410012e = ks4Var.f403412i;
            }
        }
        Iterator it5 = um3Var.f411769h.iterator();
        while (it5.hasNext()) {
            es4 es4Var = (es4) it5.next();
            List list2 = (List) ((HashMap) mapJ).get(es4Var.f398481m + "_" + es4Var.f398478g);
            if (list2 != null && !list2.isEmpty()) {
                ((sm3) list2.get(0)).f410012e = es4Var.f398478g;
            }
        }
        LinkedList linkedList = rm3Var.f409171d;
        int size = linkedList.size();
        if (size > 0 && (sm3Var2 = (sm3) linkedList.getFirst()) != null) {
            sm3Var2.f410012e = um3Var.f411765d;
        }
        int i17 = 0;
        while (true) {
            if (i17 >= size) {
                break;
            }
            sm3 sm3Var3 = (sm3) linkedList.get(i17);
            if (sm3Var3 != null) {
                int i18 = i17 + 1;
                if (i18 >= size) {
                    break;
                }
                sm3 sm3Var4 = (sm3) linkedList.get(i18);
                if (sm3Var4 != null && sm3Var3.f410013f == 0) {
                    long j16 = sm3Var4.f410012e - sm3Var3.f410012e;
                    sm3Var3.f410013f = j16 > 0 ? j16 : 0L;
                }
            }
            i17++;
        }
        if (!z16) {
            if (size <= 0 || (sm3Var = (sm3) linkedList.getLast()) == null) {
                return;
            }
            long j17 = um3Var.f411766e - sm3Var.f410012e;
            sm3Var.f410013f = j17 > 0 ? j17 : 0L;
            return;
        }
        long j18 = 0;
        for (i16 = 0; i16 < size; i16++) {
            sm3 sm3Var5 = (sm3) linkedList.get(i16);
            if (sm3Var5 != null) {
                long j19 = sm3Var5.f410013f;
                if (j19 > 0) {
                    j18 += j19;
                }
            }
        }
        um3Var.f411766e = um3Var.f411765d + j18;
    }

    public static Map j(rm3 rm3Var) {
        List arrayList;
        HashMap map = new HashMap();
        Iterator it = rm3Var.f409171d.iterator();
        while (it.hasNext()) {
            sm3 sm3Var = (sm3) it.next();
            if (sm3Var != null) {
                String str = sm3Var.f410014g;
                if (str == null || str.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(sm3Var);
                    map.put(sm3Var.f410011d + "_" + sm3Var.f410012e, arrayList2);
                } else {
                    if (!map.containsKey(sm3Var.f410014g) || (arrayList = (List) map.get(sm3Var.f410014g)) == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(sm3Var);
                    map.put(sm3Var.f410014g, arrayList);
                }
            }
        }
        return map;
    }

    public static Map k(rm3 rm3Var) {
        List arrayList;
        HashMap map = new HashMap();
        Iterator it = rm3Var.f409171d.iterator();
        while (it.hasNext()) {
            sm3 sm3Var = (sm3) it.next();
            if (sm3Var != null) {
                String str = sm3Var.f410014g;
                if (str != null && !str.isEmpty()) {
                    if (!map.containsKey(sm3Var.f410014g) || (arrayList = (List) map.get(sm3Var.f410014g)) == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(sm3Var);
                    map.put(sm3Var.f410014g, arrayList);
                } else if (!map.containsKey(sm3Var.f410011d)) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(sm3Var);
                    map.put(sm3Var.f410011d, arrayList2);
                }
            }
        }
        return map;
    }
}
