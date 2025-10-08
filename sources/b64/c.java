package b64;

import com.tencent.mm.sdk.platformtools.m2;
import e64.l0;
import e64.o0;
import e64.x;
import gf5.f80;
import gf5.g80;
import gf5.k90;
import ja0.i0;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import wk5.n0;

/* loaded from: classes10.dex */
public abstract class c {
    public static final String a(f fVar) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        b bVar = b.f12809a;
        if (bVar.a() != 0) {
            String strValueOf = "";
            if (bVar.a() == 1) {
                x xVarE = e(i0.x(fVar, false, 1, null));
                String str = xVarE != null ? xVarE.f219372d : null;
                if (str != null) {
                    strValueOf = str;
                }
            }
            if (n0.K(strValueOf)) {
                x xVar = i0.x(fVar, false, 1, null).f219273q;
                strValueOf = String.valueOf(xVar != null ? xVar.f219372d : null);
            }
            if (!n0.K(strValueOf)) {
                return strValueOf;
            }
        }
        return fVar.field_IconID;
    }

    public static final String b(f fVar) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        return p64.i.a().J() ? String.valueOf((int) (kc.f(fVar.field_CreateTime) / 3600)) : c(i0.x(fVar, false, 1, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String c(e64.o0 r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r5, r0)
            b64.b r0 = b64.b.f12809a
            int r0 = r0.a()
            java.lang.String r1 = ""
            r2 = 1
            if (r0 != r2) goto L45
            e64.x r0 = e(r5)
            r3 = 0
            if (r0 == 0) goto L2a
            java.lang.String r4 = r0.f219375g
            if (r4 == 0) goto L24
            boolean r4 = wk5.n0.K(r4)
            if (r4 == 0) goto L22
            goto L24
        L22:
            r4 = r3
            goto L25
        L24:
            r4 = r2
        L25:
            if (r4 != 0) goto L2a
            java.lang.String r5 = r0.f219375g
            goto L40
        L2a:
            java.lang.String r0 = r5.f219272p
            if (r0 == 0) goto L36
            boolean r0 = wk5.n0.K(r0)
            if (r0 == 0) goto L35
            goto L36
        L35:
            r2 = r3
        L36:
            if (r2 != 0) goto L3b
            java.lang.String r5 = r5.f219272p
            goto L40
        L3b:
            java.lang.String r5 = r5.f219263d
            if (r5 != 0) goto L40
            goto L41
        L40:
            r1 = r5
        L41:
            kotlin.jvm.internal.o.d(r1)
            goto L4b
        L45:
            java.lang.String r5 = r5.f219263d
            if (r5 != 0) goto L4a
            goto L4b
        L4a:
            r1 = r5
        L4b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b64.c.c(e64.o0):java.lang.String");
    }

    public static final String d(k90 k90Var) {
        kotlin.jvm.internal.o.g(k90Var, "<this>");
        g80 g80Var = k90Var.f241585t[11] ? k90Var.f241582q : new g80();
        kotlin.jvm.internal.o.f(g80Var.f240271d, "getPresent(...)");
        if (!r1.isEmpty()) {
            LinkedList<f80> linkedList = g80Var.f240271d;
            kotlin.jvm.internal.o.f(linkedList, "getPresent(...)");
            for (f80 f80Var : linkedList) {
                if (f80Var.f239883i <= 1) {
                    boolean[] zArr = f80Var.f239884m;
                    if (kotlin.jvm.internal.o.b(zArr[5] ? f80Var.f239882h : "", f())) {
                        String str = zArr[4] ? f80Var.f239881g : "";
                        kotlin.jvm.internal.o.f(str, "getClusterId(...)");
                        return str;
                    }
                }
            }
        }
        String topicId = k90Var.getTopicId();
        kotlin.jvm.internal.o.f(topicId, "getTopicId(...)");
        return topicId;
    }

    public static final x e(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        Object[] objArr = new Object[3];
        LinkedList clusterPresents = o0Var.f219276t;
        objArr[0] = Boolean.valueOf(clusterPresents == null || clusterPresents.isEmpty());
        objArr[1] = o0Var.f219273q;
        objArr[2] = 1;
        m2.j("MicroMsg.TextStatus.TextStatusClusterHelper", "getClusterPresent: clusterPresents.isNullOrEmpty():%s clusterPresentDeprecated:%s CLUSTER_PRESENT_VERSION:%s", objArr);
        if (clusterPresents == null || clusterPresents.isEmpty()) {
            return o0Var.f219273q;
        }
        String strF = f();
        x xVar = null;
        if (!(strF == null || strF.length() == 0)) {
            kotlin.jvm.internal.o.f(clusterPresents, "clusterPresents");
            Iterator it = clusterPresents.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                x xVar2 = (x) it.next();
                if (xVar2.f219377i <= 1 && xVar2.f219376h.equals(strF)) {
                    xVar = xVar2;
                    break;
                }
            }
        }
        return xVar == null ? (x) clusterPresents.get(clusterPresents.size() - 1) : xVar;
    }

    public static final String f() {
        LinkedList<l0> key_value_items = p64.i.a().p().f219204e;
        kotlin.jvm.internal.o.f(key_value_items, "key_value_items");
        for (l0 l0Var : key_value_items) {
            if (l0Var.f219219d.equals("cluster_present_type")) {
                return l0Var.f219220e;
            }
        }
        return null;
    }
}
