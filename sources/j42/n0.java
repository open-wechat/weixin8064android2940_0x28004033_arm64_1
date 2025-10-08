package j42;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.q2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.kr2;
import wq4.lk2;
import wq4.nk2;
import wq4.u00;
import wq4.v00;

/* loaded from: classes9.dex */
public abstract class n0 {
    /* JADX WARN: Removed duplicated region for block: B:72:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final org.json.JSONObject a(wq4.lk2 r8) {
        /*
            java.lang.String r0 = "FinderRedDotCtrlInfoExt"
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.o.g(r8, r1)
            com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo r1 = new com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo
            r1.<init>()
            r2 = 1
            r3 = 0
            java.util.LinkedList r4 = r8.f404137g     // Catch: java.lang.Exception -> L3a
            java.lang.String r5 = "show_infos"
            kotlin.jvm.internal.o.f(r4, r5)     // Catch: java.lang.Exception -> L3a
            java.util.List r4 = ph5.n0.T(r4)     // Catch: java.lang.Exception -> L3a
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> L3a
        L1e:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Exception -> L3a
            if (r5 == 0) goto L50
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Exception -> L3a
            wq4.kr2 r5 = (wq4.kr2) r5     // Catch: java.lang.Exception -> L3a
            int r6 = r5.f403379n     // Catch: java.lang.Exception -> L3a
            if (r6 != r2) goto L1e
            com.tencent.mm.protobuf.g r5 = r5.f403380o     // Catch: java.lang.Exception -> L3a
            if (r5 == 0) goto L35
            byte[] r5 = r5.f181696a     // Catch: java.lang.Exception -> L3a
            goto L36
        L35:
            r5 = r3
        L36:
            r1.parseFrom(r5)     // Catch: java.lang.Exception -> L3a
            goto L1e
        L3a:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getExtInfoJson "
            r5.<init>(r6)
            java.lang.String r4 = r4.getMessage()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r3)
        L50:
            org.json.JSONObject r4 = ah0.b0.g(r1)
            r5 = 0
            long r6 = r1.getLong(r5)
            java.lang.String r1 = ah0.v.t(r6)
            java.lang.String r6 = "object_id"
            r4.put(r6, r1)
            java.lang.String r1 = "report_ext_info"
            boolean r6 = r4.has(r1)
            if (r6 == 0) goto L84
            boolean r6 = r4.has(r1)
            if (r6 == 0) goto Lab
            java.lang.String r6 = r4.getString(r1)
            if (r6 == 0) goto L81
            int r6 = r6.length()
            if (r6 != 0) goto L7f
            goto L81
        L7f:
            r6 = r5
            goto L82
        L81:
            r6 = r2
        L82:
            if (r6 == 0) goto Lab
        L84:
            java.lang.String r6 = r8.f404147t
            if (r6 == 0) goto L90
            int r6 = r6.length()
            if (r6 != 0) goto L8f
            goto L90
        L8f:
            r2 = r5
        L90:
            if (r2 != 0) goto Lab
            java.lang.String r2 = r8.f404147t
            r4.put(r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "use ctrlInfo.report_ext_info. tipsId="
            r1.<init>(r2)
            java.lang.String r8 = r8.f404138h
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r0, r8, r3)
        Lab:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j42.n0.a(wq4.lk2):org.json.JSONObject");
    }

    public static final String b(lk2 lk2Var) {
        kotlin.jvm.internal.o.g(lk2Var, "<this>");
        String str = lk2Var.f404144q;
        return str == null ? "" : str;
    }

    public static final boolean c(lk2 lk2Var) {
        if (lk2Var == null) {
            return false;
        }
        nk2 nk2Var = new nk2();
        com.tencent.mm.protobuf.g gVar = lk2Var.f404136f;
        byte[] bArrG = gVar != null ? gVar.g() : null;
        if (bArrG != null) {
            nk2Var.parseFrom(bArrG);
        }
        return (nk2Var.getInteger(25) & 2) != 0;
    }

    public static final boolean d(lk2 lk2Var, String path) {
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(path, "path");
        Object obj = null;
        if (lk2Var != null && (linkedList = lk2Var.f404137g) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (kotlin.jvm.internal.o.b(((kr2) next).f403377i, path)) {
                    obj = next;
                    break;
                }
            }
            obj = (kr2) obj;
        }
        return obj != null;
    }

    public static final String e(lk2 lk2Var) {
        if (lk2Var == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        String string = null;
        try {
            LinkedList show_infos = lk2Var.f404137g;
            kotlin.jvm.internal.o.f(show_infos, "show_infos");
            int i16 = 0;
            for (Object obj : show_infos) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sb6.append(s0.b((kr2) obj, i16));
                i16 = i17;
            }
        } catch (Exception e16) {
            m2.s("FinderExt", "printCtrInfo forEachIndexed exception:" + e16, null);
        }
        String strT = ah0.v.t(lk2Var.C);
        v00 v00Var = lk2Var.A;
        if (v00Var != null) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append("enable=" + v00Var.f412134d);
            sb7.append("config=");
            LinkedList<u00> config = v00Var.f412137g;
            kotlin.jvm.internal.o.f(config, "config");
            for (u00 u00Var : config) {
                sb7.append("[ctrlType=" + u00Var.f411210e + ',');
                sb7.append("tabType=" + u00Var.f411209d + ']');
            }
            string = sb7.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        return "{ tipsId=" + lk2Var.f404138h + " tips_uuid=" + lk2Var.f404151x + " type=" + lk2Var.f404135e + " priority=" + lk2Var.f404134d + " start_time=" + lk2Var.f404140m + " expired=" + lk2Var.f404139i + " object_id=" + strT + " username=" + lk2Var.f404144q + " tipsShowInfo=" + ((Object) sb6) + " } clearConf=" + string;
    }

    public static void f(lk2 lk2Var, boolean z16, int i16, Object obj) {
        kr2 kr2Var;
        LinkedList linkedList;
        LinkedList linkedList2;
        LinkedList linkedList3;
        Object next;
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if (lk2Var == null || (linkedList3 = lk2Var.f404137g) == null) {
            kr2Var = null;
        } else {
            Iterator it = linkedList3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((kr2) next).f403377i, "FinderEntrance")) {
                        break;
                    }
                }
            }
            kr2Var = (kr2) next;
        }
        if (kr2Var != null && lk2Var != null) {
            q2 q2Var = q2.f230565a;
            kr2 kr2Var2 = kr2Var;
            q2.m(q2Var, lk2Var, kr2Var2, 14, null, 0L, 24, null);
            ra raVar = new ra();
            raVar.y0(lk2Var);
            q2.j(q2Var, raVar, kr2Var2, 5, 2, null, null, 48, null);
            if (kotlin.jvm.internal.o.b("Discovery", kr2Var.f403378m)) {
                ra raVar2 = new ra();
                raVar2.y0(lk2Var);
                q2Var.o(5, 1L, raVar2, kr2Var, "");
            }
        }
        if (lk2Var != null && (linkedList2 = lk2Var.f404137g) != null) {
            ah0.v.c0(linkedList2, k0.f276625d);
        }
        if (z16 && lk2Var != null && (linkedList = lk2Var.f404137g) != null) {
            ah0.v.c0(linkedList, l0.f276627d);
        }
        if (lk2Var == null || kr2Var == null) {
            return;
        }
        m2.j("removeFinderEntrance", "removeRedDot=" + lk2Var.f404151x + " includeRemoveDiscovery=" + z16, null);
    }

    public static final kr2 g(lk2 lk2Var, String path, boolean z16) {
        kotlin.jvm.internal.o.g(lk2Var, "<this>");
        kotlin.jvm.internal.o.g(path, "path");
        Iterator it = lk2Var.f404137g.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            kr2 kr2Var = (kr2) it.next();
            if (kotlin.jvm.internal.o.b(kr2Var.f403377i, path)) {
                it.remove();
                m2.j("FinderExt", "removeShowInfo removePath=".concat(path), null);
                return kr2Var;
            }
        }
        return null;
    }
}
