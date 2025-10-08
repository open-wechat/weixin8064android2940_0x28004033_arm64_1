package com.tencent.mm.plugin.newtips.model;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import rd5.t0;
import rg0.j1;
import wq4.h96;
import wq4.i96;

/* loaded from: classes9.dex */
public class p implements u0, j60.n {

    /* renamed from: f */
    public static final HashMap f143550f = new HashMap();

    /* renamed from: g */
    public static final HashMap f143551g = new HashMap();

    /* renamed from: d */
    public final Map f143552d = new HashMap();

    /* renamed from: e */
    public n f143553e = null;

    public static void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (x8.K0(kVar.field_dynamicPath)) {
                jc3.i.ga().n(kVar.field_path);
            } else {
                jc3.i.ga().o(kVar.field_dynamicPath);
            }
        }
    }

    public static void g(nc3.c cVar) {
        if (cVar == null) {
            return;
        }
        if (cVar.f309913c) {
            jc3.i.ga().o(cVar.f309911a);
        } else {
            jc3.i.ga().n(cVar.f309912b);
        }
    }

    public static void l(k kVar) {
        String str;
        int i16;
        try {
            if (kVar == null) {
                m2.e("MicroMsg.NewTips.NewTipsManager", "reportDismissNewTips, newTipsInfo is null !!", null);
                return;
            }
            try {
                Object[] objArr = new Object[3];
                objArr[0] = Integer.valueOf(kVar.field_tipId);
                objArr[1] = kVar.field_uniqueId;
                objArr[2] = x8.K0(kVar.field_dynamicPath) ? i.d(kVar.field_path) : kVar.field_dynamicPath;
                String str2 = String.format("newtips_dismiss_%d-%s-%s", objArr);
                if (a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).getBoolean(str2, false)) {
                    return;
                }
                int i17 = kVar.field_tipId;
                int i18 = kVar.field_tipType;
                long j16 = a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).getLong("newtips_gettipstime", 0L);
                try {
                    long j17 = kVar.field_beginShowTime;
                    long j18 = kVar.field_overdueTime;
                    long j19 = kVar.field_disappearTime;
                    long j26 = a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).getLong("newtips_realshow_time", 0L);
                    long j27 = a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).getLong("newtips_makeread_time", 0L);
                    long j28 = j27 - j26;
                    int i19 = kVar.field_showType;
                    String str3 = kVar.field_title;
                    String str4 = kVar.field_icon_url;
                    String strD = x8.K0(kVar.field_dynamicPath) ? i.d(kVar.field_path) : kVar.field_dynamicPath;
                    str = "MicroMsg.NewTips.NewTipsManager";
                    try {
                        m2.j(str, "newtipsreport:%d, id:%s_%s_%s", 2, Integer.valueOf(i17), kVar.field_uniqueId, strD);
                        g0.INSTANCE.c(14995, Integer.valueOf(i17), 0, Integer.valueOf(i18), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Long.valueOf(j26), Long.valueOf(j27), Long.valueOf(j28), 4, Integer.valueOf(i19), str3, str4, strD, "", 2, 0L, kVar.field_uniqueId);
                        a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).edit().putBoolean(str2, true).commit();
                    } catch (Exception e16) {
                        e = e16;
                        i16 = 0;
                        m2.n(str, e, null, new Object[i16]);
                    }
                } catch (Exception e17) {
                    e = e17;
                    str = "MicroMsg.NewTips.NewTipsManager";
                }
            } catch (Exception e18) {
                e = e18;
                str = "MicroMsg.NewTips.NewTipsManager";
            }
        } catch (Exception e19) {
            e = e19;
            str = "MicroMsg.NewTips.NewTipsManager";
            i16 = 0;
        }
    }

    public void a(int i16) {
        b(new nc3.c(i16));
    }

    public final void b(nc3.c cVar) {
        LinkedList linkedList;
        List listB = e.b(jc3.i.fa().R0(cVar));
        ArrayList arrayList = (ArrayList) listB;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            kVar.field_state = 1;
            l(kVar);
        }
        m2.j("MicroMsg.NewTips.NewTipsManager", "clickNewTip(%s) clickNewTip tipsInfos state to NEW_TIPS_STATE_DISAPPEAR. ret: %s", cVar, Integer.valueOf(jc3.i.fa().d1(listB)));
        g(cVar);
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            i96 i96Var = ((k) it5.next()).field_parents;
            if (i96Var != null && (linkedList = i96Var.f401422d) != null) {
                Iterator it6 = linkedList.iterator();
                while (it6.hasNext()) {
                    String str = (String) it6.next();
                    int iC = i.c(str);
                    nc3.c cVar2 = iC == 0 ? new nc3.c(str) : new nc3.c(iC);
                    List listR0 = jc3.i.fa().R0(cVar2);
                    ArrayList arrayList2 = (ArrayList) listR0;
                    Iterator it7 = arrayList2.iterator();
                    while (it7.hasNext()) {
                        k kVar2 = (k) it7.next();
                        kVar2.field_state = 1;
                        l(kVar2);
                    }
                    m2.j("MicroMsg.NewTips.NewTipsManager", "clickNewTip() clickNewTip parentTipsInfos(%s) state to NEW_TIPS_STATE_DISAPPEAR. ret: %s", str, Integer.valueOf(jc3.i.fa().d1(listR0)));
                    g(cVar2);
                    Iterator it8 = arrayList2.iterator();
                    while (it8.hasNext()) {
                        k kVar3 = (k) it8.next();
                        d(jc3.i.fa().O0(kVar3.field_uniqueId), kVar3, 1);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair c(nc3.c r15) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.newtips.model.p.c(nc3.c):android.util.Pair");
    }

    public final void d(List list, k kVar, int i16) {
        LinkedList linkedList;
        if (i16 >= 10) {
            m2.e("MicroMsg.NewTips.NewTipsManager", "logicDisappearParent() disappear fail!!!!!", null);
            return;
        }
        i96 i96Var = kVar.field_parents;
        if (i96Var == null || (linkedList = i96Var.f401422d) == null) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ArrayList arrayList = new ArrayList();
            int iC = i.c(str);
            nc3.c cVar = iC == 0 ? new nc3.c(str) : new nc3.c(iC);
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                k kVar2 = (k) it5.next();
                if (cVar.f309913c) {
                    if (x8.D0(kVar2.field_dynamicPath, cVar.f309911a)) {
                        kVar2.field_state = 1;
                        arrayList.add(kVar2);
                        d(list, kVar2, i16 + 1);
                        l(kVar2);
                    }
                } else if (kVar2.field_path == cVar.f309912b) {
                    kVar2.field_state = 1;
                    arrayList.add(kVar2);
                    d(list, kVar2, i16 + 1);
                    l(kVar2);
                }
            }
            jc3.i.fa().d1(arrayList);
            g(cVar);
        }
    }

    public void e(int i16, boolean z16) {
        d dVarX0 = jc3.i.aa().x0(i16);
        if (dVarX0 == null) {
            m2.e("MicroMsg.NewTips.NewTipsManager", "newTipsInfo is null , makeRead failed!!", null);
            return;
        }
        m2.j("MicroMsg.NewTips.NewTipsManager", "dancy new tips tipsId:%s, make read: %s", Integer.valueOf(i16), Boolean.valueOf(z16));
        if (dVarX0.field_tipType == 0) {
            dVarX0.field_hadRead = z16;
            jc3.i.aa().update(dVarX0, new String[0]);
        }
        if (dVarX0.field_tipType == 1) {
            dVarX0.field_hadRead = z16;
            jc3.i.aa().update(dVarX0, new String[0]);
        }
        boolean z17 = x8.f182599a;
        a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).edit().putLong("newtips_makeread_time", System.currentTimeMillis()).commit();
    }

    public final void h(int i16, int i17, int i18, String str, String str2) {
        d dVarX0 = jc3.i.aa().x0(i16);
        if (dVarX0 == null) {
            d dVar = new d();
            dVar.field_tipId = i16;
            dVar.field_tipVersion = i17;
            dVar.field_tipkey = str;
            dVar.field_tipType = i18;
            if (dVar.field_tipsShowInfo == null) {
                dVar.field_tipsShowInfo = new h96();
            }
            dVar.field_tipsShowInfo.f400645g = str2;
            jc3.i.aa().insert(dVar);
            if (i18 == 0) {
                if (dVar.field_isExit && i17 == dVar.field_tipVersion) {
                    return;
                }
                j1.d().g(new b(i16, i17, str));
                return;
            }
            return;
        }
        if (i18 == 0 && (!dVarX0.field_isExit || i17 != dVarX0.field_tipVersion)) {
            j1.d().g(new b(i16, i17, str));
        }
        if ((i18 != 0 || i17 == dVarX0.field_tipVersion) && (i18 != 1 || i17 <= dVarX0.field_tipVersion)) {
            return;
        }
        dVarX0.field_tipId = i16;
        dVarX0.field_tipVersion = i17;
        dVarX0.field_tipkey = str;
        dVarX0.field_tipType = i18;
        dVarX0.field_isExit = false;
        if (dVarX0.field_tipsShowInfo == null) {
            dVarX0.field_tipsShowInfo = new h96();
        }
        dVarX0.field_tipsShowInfo.f400645g = str2;
        jc3.i.aa().update(dVarX0, new String[0]);
    }

    public void i(String str) {
        if (a3.q()) {
            j(str, null);
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCString(str), o.class, null);
        }
    }

    public void j(String str, jc3.l lVar) {
        boolean z16 = x8.f182599a;
        boolean z17 = r4.H("new_tips_" + rg0.m.i()).getBoolean(str == null ? "null" : str, false);
        m2.j("MicroMsg.NewTips.NewTipsManager", "registerLocalNewTips() uniqueId(%s) isReject(%s)", str, Boolean.valueOf(z17));
        if (z17) {
            return;
        }
        if (lVar != null) {
            jc3.m.f279135a.put(str, lVar);
        }
        j1.d().g(new c(str));
        m2.j("MicroMsg.NewTips.NewTipsManager", "registerLocalNewTips() uniqueId:%s", str);
    }

    public void k(a aVar) {
        if (aVar == null) {
            m2.j("MicroMsg.NewTips.NewTipsManager", "registerNewTips() iNewTipsView is null", null);
            return;
        }
        if (x8.K0(aVar.getPath())) {
            m2.j("MicroMsg.NewTips.NewTipsManager", "registerNewTips() iNewTipsView.getPath() is null", null);
            return;
        }
        if (aVar.r()) {
            String path = aVar.getPath();
            HashMap map = f143551g;
            WeakReference weakReference = (WeakReference) map.get(path);
            if (weakReference != null && aVar.equals((a) weakReference.get())) {
                m2.j("MicroMsg.NewTips.NewTipsManager", "registerNewTips(%s) iNewTipsView had registed!", path);
                o(path);
                return;
            } else {
                map.put(path, new WeakReference(aVar));
                o(path);
            }
        } else {
            int iC = i.c(aVar.getPath());
            HashMap map2 = f143550f;
            WeakReference weakReference2 = (WeakReference) map2.get(Integer.valueOf(iC));
            if (weakReference2 != null && aVar.equals((a) weakReference2.get())) {
                m2.j("MicroMsg.NewTips.NewTipsManager", "registerNewTips(%s) iNewTipsView had registed!", aVar.getPath());
                n(iC);
                return;
            } else {
                map2.put(Integer.valueOf(iC), new WeakReference(aVar));
                n(iC);
            }
        }
        m2.j("MicroMsg.NewTips.NewTipsManager", "registerNewTips() register %s (%s) [%s] (%s)", aVar.getPath(), Boolean.valueOf(aVar.r()), aVar.toString(), aVar.getClass().getName() + "@" + Integer.toHexString(aVar.hashCode()));
    }

    public void m(int i16, long j16) {
        d dVarX0 = jc3.i.aa().x0(i16);
        if (dVarX0 == null) {
            m2.e("MicroMsg.NewTips.NewTipsManager", "setPageStayTime fail! newTipsInfo is null!!", null);
        } else {
            dVarX0.field_pagestaytime = j16;
            jc3.i.aa().update(dVarX0, new String[0]);
        }
    }

    public void n(int i16) {
        if (i16 == 0) {
            m2.j("MicroMsg.NewTips.NewTipsManager", "showNewTip() path == 0", null);
        } else {
            p((WeakReference) f143550f.get(Integer.valueOf(i16)), new nc3.c(i16));
        }
    }

    public void o(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.NewTips.NewTipsManager", "showNewTip() dynamicPath is null", null);
        } else {
            p((WeakReference) f143551g.get(str), new nc3.c(str));
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.NewTips.NewTipsManager", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var.getType() == 597 && i16 == 0 && i17 == 0) {
            b bVar = (b) n1Var;
            boolean z16 = bVar.f143534f;
            d dVarX0 = jc3.i.aa().x0(bVar.f143535g);
            if (dVarX0 != null) {
                dVarX0.field_isReject = z16;
                m2.j("MicroMsg.NewTips.NewTipsManager", "Newtips push is reject: %s", Boolean.valueOf(z16));
                jc3.i.aa().update(dVarX0, new String[0]);
            }
        }
    }

    public final void p(WeakReference weakReference, nc3.c cVar) {
        if (weakReference == null) {
            m2.j("MicroMsg.NewTips.NewTipsManager", "showNewTip() weakReference(%s) is null", cVar);
            return;
        }
        a aVar = (a) weakReference.get();
        if (aVar == null) {
            m2.j("MicroMsg.NewTips.NewTipsManager", "showNewTip() curNewTip(%s) is null", cVar);
        } else {
            if (i.h(aVar)) {
                m2.j("MicroMsg.NewTips.NewTipsManager", "showNewTip() curNewTip(%s) is show old new tip", cVar);
                return;
            }
            ((t0) t0.f344539d).g(new l(this, cVar, aVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public void q(String str) {
        String str2;
        int i16;
        String strD;
        Iterator it;
        if (str != null) {
            Map map = this.f143552d;
            if (((HashMap) map).containsKey(str)) {
                List list = (List) ((HashMap) map).remove(str);
                ?? r56 = 0;
                if (list == null) {
                    str2 = null;
                    m2.e("MicroMsg.NewTips.NewTipsManager", "reportShowNewTips, newTipsInfo is null !!", null);
                    return;
                }
                try {
                    if (list.isEmpty()) {
                        str2 = null;
                        try {
                            m2.e("MicroMsg.NewTips.NewTipsManager", "reportShowNewTips, newTipsInfo is null !!", null);
                            return;
                        } catch (Exception e16) {
                            e = e16;
                            i16 = 0;
                            m2.n("MicroMsg.NewTips.NewTipsManager", e, str2, new Object[i16]);
                        }
                    }
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        k kVar = (k) it5.next();
                        Object[] objArr = new Object[3];
                        objArr[r56] = Integer.valueOf(kVar.field_tipId);
                        objArr[1] = kVar.field_uniqueId;
                        if (x8.K0(kVar.field_dynamicPath)) {
                            try {
                                strD = i.d(kVar.field_path);
                            } catch (Exception e17) {
                                e = e17;
                                i16 = r56;
                                str2 = null;
                            }
                        } else {
                            strD = kVar.field_dynamicPath;
                        }
                        objArr[2] = strD;
                        String str3 = String.format("newtips_show_%d-%s-%s", objArr);
                        if (a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", r56).getBoolean(str3, r56)) {
                            it = it5;
                        } else {
                            int i17 = kVar.field_tipId;
                            int i18 = kVar.field_tipType;
                            long j16 = a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", r56).getLong("newtips_gettipstime", 0L);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", r56).edit().putLong("newtips_realshow_time", jCurrentTimeMillis).commit();
                            int i19 = kVar.field_showType;
                            String str4 = kVar.field_title;
                            String str5 = kVar.field_icon_url;
                            String strD2 = x8.K0(kVar.field_dynamicPath) ? i.d(kVar.field_path) : kVar.field_dynamicPath;
                            it = it5;
                            m2.j("MicroMsg.NewTips.NewTipsManager", "newtipsreport:%d, id:%s_%s_%s", 1, Integer.valueOf(i17), kVar.field_uniqueId, strD2);
                            g0.INSTANCE.c(14995, Integer.valueOf(i17), 0, Integer.valueOf(i18), Long.valueOf(j16), "", "", "", Long.valueOf(jCurrentTimeMillis), "", "", "", Integer.valueOf(i19), str4, str5, strD2, "", 1, 0, kVar.field_uniqueId);
                            a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).edit().putBoolean(str3, true).commit();
                        }
                        it5 = it;
                        r56 = 0;
                    }
                    return;
                } catch (Exception e18) {
                    e = e18;
                    str2 = null;
                    i16 = 0;
                    m2.n("MicroMsg.NewTips.NewTipsManager", e, str2, new Object[i16]);
                }
                m2.n("MicroMsg.NewTips.NewTipsManager", e, str2, new Object[i16]);
            }
        }
    }

    public void r(a aVar) {
        if (aVar == null) {
            m2.j("MicroMsg.NewTips.NewTipsManager", "unRegisterNewTips() iNewTipsView is null", null);
            return;
        }
        if (x8.K0(aVar.getPath())) {
            m2.j("MicroMsg.NewTips.NewTipsManager", "unRegisterNewTips() iNewTipsView.getPath() is null", null);
            return;
        }
        if (aVar.r()) {
            String path = aVar.getPath();
            HashMap map = f143551g;
            if (((WeakReference) map.get(path)) != null) {
                map.remove(path);
            }
        } else {
            int iC = i.c(aVar.getPath());
            HashMap map2 = f143550f;
            if (((WeakReference) map2.get(Integer.valueOf(iC))) != null) {
                map2.remove(Integer.valueOf(iC));
            }
        }
        m2.j("MicroMsg.NewTips.NewTipsManager", "unRegisterNewTips %s %s", aVar.getPath(), Boolean.valueOf(aVar.r()));
    }
}
