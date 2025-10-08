package d35;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;

/* loaded from: classes.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i1 f207880d = new i1();

    public i1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        HashMap map = state.C;
        HashMap map2 = state.f419619x;
        LinkedList linkedList = state.f419610o;
        if (dVar != null && (dVar instanceof x25.r0)) {
            x25.r0 r0Var = (x25.r0) dVar;
            boolean zContains = linkedList.contains(r0Var.f419632b.f351530f);
            s25.j jVar = r0Var.f419632b;
            if (zContains) {
                linkedList.remove(jVar.f351530f);
                ft4.d dVar2 = state.f233567d;
                if (dVar2 != null) {
                    dVar2.a(new x25.u0(x25.t0.f419643e, x25.s0.f419636d));
                }
                map.remove(jVar.f351530f);
            } else if (state.f419607i <= 0 || linkedList.size() < state.f419607i) {
                linkedList.add(jVar.f351530f);
                Long lValueOf = Long.valueOf(kc.a());
                String str = jVar.f351530f;
                map2.put(str, lValueOf);
                ft4.d dVar3 = state.f233567d;
                if (dVar3 != null) {
                    dVar3.a(new x25.u0(x25.t0.f419642d, x25.s0.f419636d));
                }
                x25.j0 j0Var = new x25.j0();
                j0Var.f419600a = r0Var.f419634d;
                map.put(str, j0Var);
            } else {
                ft4.d dVar4 = state.f233567d;
                if (dVar4 != null) {
                    dVar4.a(new x25.u0(x25.t0.f419642d, x25.s0.f419637e));
                }
            }
        }
        ft4.d dVar5 = state.f233567d;
        if (dVar5 != null && (dVar5 instanceof x25.v0)) {
            x25.v0 v0Var = (x25.v0) dVar5;
            if (linkedList.contains(v0Var.f419652b)) {
                String str2 = v0Var.f419652b;
                linkedList.remove(str2);
                map.remove(str2);
            }
        }
        ft4.d dVar6 = state.f233567d;
        if (dVar6 != null && (dVar6 instanceof x25.w)) {
            x25.w wVar = (x25.w) dVar6;
            List listB0 = wk5.n0.b0(wVar.f419654c, new String[]{" "}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listB0) {
                if (!wk5.n0.K((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            String str3 = wVar.f419654c;
            if (!wk5.n0.K(str3)) {
                String str4 = wVar.f419653b;
                state.f419616u = str4;
                state.f419618w = str3;
                state.f419617v = null;
                if (arrayList.size() > 1) {
                    ft4.d dVar7 = state.f233567d;
                    if (dVar7 != null) {
                        dVar7.a(new x25.x(str4, str3, arrayList, true));
                    }
                } else {
                    ft4.d dVar8 = state.f233567d;
                    if (dVar8 != null) {
                        dVar8.a(new x25.x(str4, str3, arrayList, false));
                    }
                }
            } else {
                state.f419616u = null;
                state.f419618w = null;
                state.f419617v = null;
            }
        }
        ft4.d dVar9 = state.f233567d;
        if (dVar9 != null && (dVar9 instanceof x25.u)) {
            state.f419615t = ((x25.u) dVar9).f419645b;
            if (!(!wk5.n0.K(r0.f419646c))) {
                state.f419616u = null;
                state.f419618w = null;
                state.f419617v = null;
            }
        }
        ft4.d dVar10 = state.f233567d;
        if (dVar10 != null && (dVar10 instanceof x25.h0)) {
            x25.h0 h0Var = (x25.h0) dVar10;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : h0Var.f419594b) {
                if (!linkedList.contains((String) obj3)) {
                    arrayList2.add(obj3);
                }
            }
            if (state.f419607i <= 0 || linkedList.size() + arrayList2.size() <= state.f419607i) {
                ArrayList arrayList3 = new ArrayList();
                List list = h0Var.f419594b;
                for (Object obj4 : list) {
                    if (!linkedList.contains((String) obj4)) {
                        arrayList3.add(obj4);
                    }
                }
                linkedList.addAll(arrayList3);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    map2.put((String) it.next(), Long.valueOf(kc.c()));
                }
            } else {
                ft4.d dVar11 = state.f233567d;
                if (dVar11 != null) {
                    dVar11.a(new x25.u0(x25.t0.f419642d, x25.s0.f419637e));
                }
            }
        }
        ft4.d dVar12 = state.f233567d;
        if (dVar12 != null && (dVar12 instanceof x25.p)) {
            x25.p pVar = (x25.p) dVar12;
            linkedList.clear();
            linkedList.addAll(pVar.f419627b);
            Iterator it5 = pVar.f419627b.iterator();
            while (it5.hasNext()) {
                map2.put((String) it5.next(), Long.valueOf(kc.c()));
            }
        }
        ft4.d dVar13 = state.f233567d;
        if (dVar13 != null && (dVar13 instanceof x25.i0)) {
            x25.i0 i0Var = (x25.i0) dVar13;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : i0Var.f419598b) {
                if (!linkedList.contains((String) obj5)) {
                    arrayList4.add(obj5);
                }
            }
            linkedList.addAll(arrayList4);
            linkedList.removeAll(ph5.n0.V0(i0Var.f419599c));
            Iterator it6 = i0Var.f419598b.iterator();
            while (it6.hasNext()) {
                map2.put((String) it6.next(), Long.valueOf(kc.c()));
            }
        }
        ft4.d dVar14 = state.f233567d;
        if (dVar14 != null && (dVar14 instanceof x25.k0)) {
            x25.k0 k0Var = (x25.k0) dVar14;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj6 : k0Var.f419601b) {
                if (!linkedList.contains((String) obj6)) {
                    arrayList5.add(obj6);
                }
            }
            Iterator it7 = arrayList5.iterator();
            while (it7.hasNext()) {
                String str5 = (String) it7.next();
                x25.j0 j0Var2 = new x25.j0();
                j0Var2.f419600a = k0Var.f419602c;
                map.put(str5, j0Var2);
            }
            linkedList.clear();
            List list2 = k0Var.f419601b;
            linkedList.addAll(list2);
            Iterator it8 = list2.iterator();
            while (it8.hasNext()) {
                map2.put((String) it8.next(), Long.valueOf(kc.c()));
            }
        }
        return oh5.f0.f319900a;
    }
}
