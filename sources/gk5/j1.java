package gk5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kk5.c2;
import kk5.l2;
import kk5.p1;
import kk5.r1;
import nj5.l1;
import nj5.s1;
import ti5.e2;

/* loaded from: classes14.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final t f247974a;

    /* renamed from: b, reason: collision with root package name */
    public final j1 f247975b;

    /* renamed from: c, reason: collision with root package name */
    public final String f247976c;

    /* renamed from: d, reason: collision with root package name */
    public final String f247977d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f247978e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f247979f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f247980g;

    public j1(t c16, j1 j1Var, List typeParameterProtos, String debugName, String containerPresentableName) {
        Map linkedHashMap;
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.o.g(debugName, "debugName");
        kotlin.jvm.internal.o.g(containerPresentableName, "containerPresentableName");
        this.f247974a = c16;
        this.f247975b = j1Var;
        this.f247976c = debugName;
        this.f247977d = containerPresentableName;
        q qVar = c16.f248040a;
        this.f247978e = ((jk5.u) qVar.f248008a).d(new d1(this));
        this.f247979f = ((jk5.u) qVar.f248008a).d(new f1(this));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = ph5.q0.f327432d;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = typeParameterProtos.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                s1 s1Var = (s1) it.next();
                linkedHashMap.put(Integer.valueOf(s1Var.f312303g), new ik5.r0(this.f247974a, s1Var, i16));
                i16++;
            }
        }
        this.f247980g = linkedHashMap;
    }

    public static final List e(l1 l1Var, j1 j1Var) {
        List list = l1Var.f312157g;
        kotlin.jvm.internal.o.f(list, "getArgumentList(...)");
        l1 l1VarA = pj5.j.a(l1Var, j1Var.f247974a.f248043d);
        List listE = l1VarA != null ? e(l1VarA, j1Var) : null;
        if (listE == null) {
            listE = ph5.p0.f327427d;
        }
        return ph5.n0.r0(list, listE);
    }

    public static final ti5.g h(j1 j1Var, l1 l1Var, int i16) {
        sj5.b bVarA = t0.a(j1Var.f247974a.f248041b, i16);
        List listW = vk5.d0.w(vk5.d0.n(vk5.v.e(l1Var, new h1(j1Var)), i1.f247973d));
        int iF = vk5.d0.f(vk5.v.e(bVarA, g1.f247966d));
        while (true) {
            ArrayList arrayList = (ArrayList) listW;
            if (arrayList.size() >= iF) {
                return j1Var.f247974a.f248040a.f248019l.a(bVarA, listW);
            }
            arrayList.add(0);
        }
    }

    public final kk5.z0 a(kk5.o0 o0Var, kk5.o0 o0Var2) {
        qi5.o oVarE = ok5.c.e(o0Var);
        ui5.k annotations = o0Var.getAnnotations();
        kk5.o0 o0VarF = qi5.j.f(o0Var);
        List listD = qi5.j.d(o0Var);
        List listQ = ph5.n0.Q(qi5.j.g(o0Var), 1);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listQ, 10));
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(((l2) it.next()).getType());
        }
        return qi5.j.b(oVarE, annotations, o0VarF, listD, arrayList, null, o0Var2, true).A0(o0Var.x0());
    }

    public final List b() {
        return ph5.n0.Q0(this.f247980g.values());
    }

    public final e2 c(int i16) {
        e2 e2Var = (e2) this.f247980g.get(Integer.valueOf(i16));
        if (e2Var != null) {
            return e2Var;
        }
        j1 j1Var = this.f247975b;
        if (j1Var != null) {
            return j1Var.c(i16);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kk5.z0 d(nj5.l1 r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 1063
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gk5.j1.d(nj5.l1, boolean):kk5.z0");
    }

    public final r1 f(List list, ui5.k annotations, c2 c2Var, ti5.m mVar) {
        r1 r1VarB;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((kk5.t) ((p1) it.next())).getClass();
            kotlin.jvm.internal.o.g(annotations, "annotations");
            if (annotations.isEmpty()) {
                r1.f291205e.getClass();
                r1VarB = r1.f291206f;
            } else {
                r1VarB = r1.f291205e.b(ph5.b0.c(new kk5.o(annotations)));
            }
            arrayList.add(r1VarB);
        }
        return r1.f291205e.b(ph5.d0.r(arrayList));
    }

    public final kk5.o0 g(l1 proto) {
        l1 l1VarA;
        kotlin.jvm.internal.o.g(proto, "proto");
        if (!((proto.f312156f & 2) == 2)) {
            return d(proto, true);
        }
        t tVar = this.f247974a;
        String string = tVar.f248041b.getString(proto.f312159i);
        kk5.z0 z0VarD = d(proto, true);
        pj5.k typeTable = tVar.f248043d;
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        int i16 = proto.f312156f;
        if ((i16 & 4) == 4) {
            l1VarA = proto.f312160m;
        } else {
            l1VarA = (i16 & 8) == 8 ? typeTable.a(proto.f312161n) : null;
        }
        kotlin.jvm.internal.o.d(l1VarA);
        return tVar.f248040a.f248017j.a(proto, string, z0VarD, d(l1VarA, true));
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f247976c);
        j1 j1Var = this.f247975b;
        if (j1Var == null) {
            str = "";
        } else {
            str = ". Child of " + j1Var.f247976c;
        }
        sb6.append(str);
        return sb6.toString();
    }
}
