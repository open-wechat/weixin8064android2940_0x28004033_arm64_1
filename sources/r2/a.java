package r2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;
import ph5.p0;
import u2.b;
import u2.h0;
import u2.k;
import u2.l;
import u2.x;
import z1.e;
import z1.f;

/* loaded from: classes12.dex */
public abstract class a {
    public static final boolean a(List list) {
        List arrayList;
        long j16;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() == 0 || list.size() == 1) {
            arrayList = p0.f327427d;
        } else {
            arrayList = new ArrayList();
            Object obj = list.get(0);
            int iH = c0.h(list);
            int i16 = 0;
            while (i16 < iH) {
                i16++;
                Object obj2 = list.get(i16);
                x xVar = (x) obj2;
                x xVar2 = (x) obj;
                arrayList.add(new e(f.a(Math.abs(e.c(xVar2.d().a()) - e.c(xVar.d().a())), Math.abs(e.d(xVar2.d().a()) - e.d(xVar.d().a())))));
                obj = obj2;
            }
        }
        if (arrayList.size() == 1) {
            j16 = ((e) n0.V(arrayList)).f441011a;
        } else {
            if (arrayList.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object objV = n0.V(arrayList);
            int iH2 = c0.h(arrayList);
            if (1 <= iH2) {
                int i17 = 1;
                while (true) {
                    objV = new e(e.f(((e) objV).f441011a, ((e) arrayList.get(i17)).f441011a));
                    if (i17 == iH2) {
                        break;
                    }
                    i17++;
                }
            }
            j16 = ((e) objV).f441011a;
        }
        return e.d(j16) < e.c(j16);
    }

    public static final boolean b(x xVar) {
        o.g(xVar, "<this>");
        k kVarF = xVar.f();
        u2.n0 n0Var = h0.f369021a;
        return (l.a(kVarF, h0.f369026f) == null && l.a(xVar.f(), h0.f369025e) == null) ? false : true;
    }

    public static final void c(x node, h4.l info) {
        o.g(node, "node");
        o.g(info, "info");
        s.e.a(l.a(node.f(), h0.f369027g));
        x xVarG = node.g();
        if (xVarG == null || l.a(xVarG.f(), h0.f369025e) == null) {
            return;
        }
        b bVar = (b) l.a(xVarG.f(), h0.f369026f);
        if (bVar != null) {
            if (bVar.f368998a < 0 || bVar.f368999b < 0) {
                return;
            }
        }
        if (node.f().d(h0.f369042v)) {
            ArrayList arrayList = new ArrayList();
            List listH = xVarG.h();
            int size = listH.size();
            for (int i16 = 0; i16 < size; i16++) {
                x xVar = (x) listH.get(i16);
                if (xVar.f().d(h0.f369042v)) {
                    arrayList.add(xVar);
                }
            }
            if (!arrayList.isEmpty()) {
                boolean zA = a(arrayList);
                int size2 = arrayList.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    x xVar2 = (x) arrayList.get(i17);
                    if (xVar2.f369102f == node.f369102f) {
                        int i18 = zA ? 0 : i17;
                        int i19 = zA ? i17 : 0;
                        k kVarF = xVar2.f();
                        u2.n0 key = h0.f369042v;
                        kVarF.getClass();
                        o.g(key, "key");
                        Object obj = ((LinkedHashMap) kVarF.f369068d).get(key);
                        if (obj == null) {
                            obj = Boolean.FALSE;
                        }
                        info.o(h4.k.a(i18, 1, i19, 1, false, ((Boolean) obj).booleanValue()));
                    }
                }
            }
        }
    }
}
