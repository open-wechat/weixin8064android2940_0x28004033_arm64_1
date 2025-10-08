package fy1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import ox1.q;
import wq4.fu3;
import wq4.js4;
import wq4.ma;
import wq4.pm6;
import wq4.qm6;
import wq4.ro5;
import wq4.sm3;
import wq4.tm3;
import wq4.to5;
import wq4.um3;
import wq4.uo5;
import wq4.vo5;

/* loaded from: classes14.dex */
public abstract class f {
    public static JSONObject a(um3 um3Var) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tbe", um3Var.f411765d);
            long j16 = um3Var.f411766e - um3Var.f411765d;
            if (j16 <= 0) {
                j16 = 0;
            }
            jSONObject.put("in", j16);
            jSONObject.put("vv", "2.0");
            return jSONObject;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellSessionReport", e16, "createJSONObjectHead, crash: %s", e16.getMessage());
            return null;
        }
    }

    public static void b(Map map) {
        List arrayList;
        uo5 uo5VarA = cy1.i.a("mmkv_key_hellSPMatchSuche_");
        if (uo5VarA != null) {
            LinkedList linkedList = uo5VarA.f411812d;
            if (linkedList.isEmpty()) {
                return;
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                to5 to5Var = (to5) it.next();
                if (map.containsKey(Long.valueOf(to5Var.f410904g))) {
                    arrayList = (List) map.get(Long.valueOf(to5Var.f410904g));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                } else {
                    arrayList = new ArrayList();
                }
                arrayList.add(to5Var);
                map.put(Long.valueOf(to5Var.f410904g), arrayList);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01d6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map c(java.util.Map r17, wq4.ks4 r18) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fy1.f.c(java.util.Map, wq4.ks4):java.util.Map");
    }

    public static Map d(sm3 sm3Var, List list) {
        HashSet hashSet = new HashSet();
        String strH = fx1.b.h(sm3Var.f410011d);
        if (strH == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vo5 vo5Var = (vo5) it.next();
            boolean z16 = true;
            ro5 ro5Var = (ro5) vo5Var.f412694f.get(vo5Var.f412698m + 1);
            boolean zEquals = strH.equals(fx1.b.h(ro5Var.f409206d));
            LinkedList linkedList = vo5Var.f412694f;
            boolean z17 = false;
            if (zEquals) {
                int i16 = vo5Var.f412698m + 1;
                vo5Var.f412698m = i16;
                if (i16 == linkedList.size() - 1) {
                    vo5Var.f412698m = -1;
                } else {
                    z16 = false;
                }
                f(sm3Var, ro5Var, vo5Var.f412693e);
                Iterator it5 = sm3Var.f410015h.iterator();
                while (it5.hasNext()) {
                    tm3 tm3Var = (tm3) it5.next();
                    if (tm3Var != null) {
                        hashSet.add(tm3Var.f410867f);
                    }
                }
                z17 = z16;
            } else {
                ro5 ro5Var2 = (ro5) linkedList.get(0);
                if (strH.equals(fx1.b.h(ro5Var2.f409206d))) {
                    vo5Var.f412698m = 0;
                    f(sm3Var, ro5Var2, vo5Var.f412693e);
                } else {
                    vo5Var.f412698m = -1;
                }
            }
            to5 to5Var = new to5();
            to5Var.f410901d = vo5Var.f412698m;
            to5Var.f410902e = z17;
            long j16 = vo5Var.f412693e;
            to5Var.f410904g = j16;
            to5Var.f410903f = sm3Var.f410014g;
            to5Var.f410907m = vo5Var.f412696h;
            to5Var.f410905h = vo5Var.f412695g;
            map.put(Long.valueOf(j16), to5Var);
        }
        if (!hashSet.isEmpty()) {
            List listD = cy1.a.d();
            if (listD != null && !listD.isEmpty()) {
                Iterator it6 = hashSet.iterator();
                while (it6.hasNext()) {
                    String str = (String) it6.next();
                    if (str != null && !listD.contains(str)) {
                        listD.add(str);
                    }
                }
                if (!listD.isEmpty()) {
                    ma maVar = new ma();
                    maVar.f404793d.addAll(listD);
                    cy1.a.c(maVar);
                }
            } else if (!hashSet.isEmpty()) {
                ma maVar2 = new ma();
                maVar2.f404793d.addAll(hashSet);
                cy1.a.c(maVar2);
            }
        }
        return map;
    }

    public static boolean e(String str, long j16) {
        int length;
        if (str == null) {
            return false;
        }
        try {
            length = str.getBytes().length;
        } catch (Exception unused) {
            length = str.length();
        }
        return length >= 20480 || System.currentTimeMillis() - j16 >= 3600000;
    }

    public static void f(sm3 sm3Var, ro5 ro5Var, long j16) {
        LinkedList linkedList;
        Iterator it = sm3Var.f410018n.iterator();
        while (it.hasNext()) {
            pm6 pm6Var = (pm6) it.next();
            if (pm6Var != null) {
                fu3 fu3Var = new fu3();
                fu3Var.f399382d = j16;
                Iterator it5 = ro5Var.f409208f.iterator();
                while (true) {
                    boolean zHasNext = it5.hasNext();
                    linkedList = fu3Var.f399383e;
                    if (!zHasNext) {
                        break;
                    }
                    qm6 qm6Var = (qm6) it5.next();
                    if (qm6Var != null && (qm6Var.f408395d.equals(pm6Var.f407502d) || qm6Var.f408400i.equals(pm6Var.f407503e))) {
                        if (q.f323047a.d(pm6Var.f407506h, qm6Var.f408401m)) {
                            m2.j("HABBYGE-MALI.HellSessionReport", "recordRealDataPath: id=%s, res=%s", pm6Var.f407502d, pm6Var.f407503e);
                            pm6Var.f407515t = false;
                            Iterator it6 = qm6Var.f408399h.iterator();
                            while (it6.hasNext()) {
                                js4 js4Var = (js4) it6.next();
                                if (js4Var != null) {
                                    linkedList.add(js4Var.f402673e);
                                }
                            }
                        }
                    }
                }
                if (!linkedList.isEmpty()) {
                    pm6Var.f407514s.add(fu3Var);
                }
            }
        }
    }
}
