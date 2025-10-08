package b35;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import r53.i3;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f11831d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(g1 g1Var) {
        super(1);
        this.f11831d = g1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Throwable] */
    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 l0Var;
        g1 g1Var;
        Object obj2;
        x25.l0 l0Var2;
        zk5.u uVar;
        HashSet hashSet;
        hs2.b bVar;
        ArrayList arrayList;
        g1 g1Var2;
        String str;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.w wVar = (x25.w) state.a(x25.w.class);
        boolean z16 = true;
        int i16 = 0;
        zk5.u uVar2 = null;
        g1 g1Var3 = this.f11831d;
        if (wVar == null) {
            l0Var = state;
            g1Var = g1Var3;
        } else if (!wk5.n0.K(wVar.f419654c)) {
            ft4.e eVar = wVar.f233568a;
            if (eVar == null || !(eVar instanceof x25.x)) {
                l0Var = state;
                g1Var = g1Var3;
            } else {
                x25.x xVar = (x25.x) eVar;
                g1Var3.getClass();
                StringBuilder sb6 = new StringBuilder("startSearch ");
                String str2 = xVar.f419658b;
                sb6.append(str2);
                sb6.append(", multiSearch:");
                boolean z17 = xVar.f419660d;
                sb6.append(z17);
                m2.j("MicroMsg.SelectContactAddressBookSearchUIC", sb6.toString(), null);
                ArrayList arrayList2 = g1Var3.f11736f;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
                }
                arrayList2.clear();
                HashMap map = new HashMap();
                hs2.b bVar2 = hs2.b.f264699d;
                HashSet hashSet2 = state.f419611p;
                String str3 = "MicroMsg.SelectContactAddressBookSearchUIC";
                int i17 = 7;
                oh5.g gVar = g1Var3.f11735e;
                if (z17) {
                    h2 h2VarB = q2.b(0, 0, null, 7, null);
                    ArrayList arrayList3 = new ArrayList();
                    int i18 = 0;
                    for (Object obj3 : xVar.f419659c) {
                        int i19 = i18 + 1;
                        if (i18 < 0) {
                            ?? r96 = uVar2;
                            ph5.c0.p();
                            throw r96;
                        }
                        String str4 = (String) obj3;
                        if (wk5.n0.K(str4) ^ z16) {
                            h2 h2VarB2 = q2.b(i16, i16, uVar2, i17, uVar2);
                            fs2.t tVar = new fs2.t();
                            tVar.f233111c = str4;
                            tVar.f233110b = 16;
                            tVar.f233120l = bVar2;
                            tVar.f233122n = (q3) ((oh5.n) gVar).getValue();
                            tVar.f233115g = new int[]{131072};
                            hashSet = hashSet2;
                            bVar = bVar2;
                            arrayList = arrayList2;
                            l0Var2 = state;
                            str = str3;
                            tVar.f233121m = new t0(g1Var3, xVar, h2VarB2, i18, true);
                            tVar.f233124p = true;
                            tVar.f233118j.addAll(hashSet);
                            fs2.c cVarOb = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
                            m2.j(str, "startSearch multi " + cVarOb.hashCode(), null);
                            arrayList.add(cVarOb);
                            LifecycleScope lifecycleScopeB3 = g1Var3.B3();
                            if (lifecycleScopeB3 != null) {
                                g1Var2 = g1Var3;
                                uVar = null;
                                us4.i.d(lifecycleScopeB3, null, new a1(h2VarB2, map, i18, g1Var3, xVar, arrayList3, h2VarB, null), 1, null);
                            } else {
                                g1Var2 = g1Var3;
                                uVar = null;
                            }
                        } else {
                            l0Var2 = state;
                            uVar = uVar2;
                            hashSet = hashSet2;
                            bVar = bVar2;
                            arrayList = arrayList2;
                            g1Var2 = g1Var3;
                            str = str3;
                        }
                        str3 = str;
                        hashSet2 = hashSet;
                        arrayList2 = arrayList;
                        uVar2 = uVar;
                        state = l0Var2;
                        i18 = i19;
                        g1Var3 = g1Var2;
                        bVar2 = bVar;
                        z16 = true;
                        i16 = 0;
                        i17 = 7;
                    }
                    l0Var = state;
                    g1 g1Var4 = g1Var3;
                    LifecycleScope lifecycleScopeB32 = g1Var4.B3();
                    if (lifecycleScopeB32 != null) {
                        us4.i.d(lifecycleScopeB32, null, new c1(h2VarB, g1Var4, xVar, map, null), 1, null);
                    }
                    g1Var = g1Var4;
                } else {
                    l0Var = state;
                    h2 h2VarB3 = q2.b(0, 0, null, 7, null);
                    fs2.t tVar2 = new fs2.t();
                    tVar2.f233111c = str2;
                    tVar2.f233110b = 16;
                    tVar2.f233120l = bVar2;
                    tVar2.f233122n = (q3) ((oh5.n) gVar).getValue();
                    g1Var = g1Var3;
                    if (((Boolean) ((oh5.n) g1Var.f11734d).getValue()).booleanValue()) {
                        tVar2.f233115g = new int[]{131072};
                    } else {
                        tVar2.f233115g = new int[]{131072, 131081};
                    }
                    tVar2.f233121m = new t0(g1Var, xVar, h2VarB3, 0, false);
                    tVar2.f233124p = true;
                    tVar2.f233118j.addAll(hashSet2);
                    fs2.c cVarOb2 = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar2);
                    m2.j(str3, "startSearch " + cVarOb2.hashCode(), null);
                    arrayList2.add(cVarOb2);
                    LifecycleScope lifecycleScopeB33 = g1Var.B3();
                    if (lifecycleScopeB33 != null) {
                        us4.i.d(lifecycleScopeB33, null, new e1(h2VarB3, map, g1Var, xVar, null), 1, null);
                    }
                }
            }
            g1.J3(g1Var).k().setVisibility(8);
            g1.J3(g1Var).h().setVisibility(0);
        } else {
            l0Var = state;
            g1Var = g1Var3;
            g1.J3(g1Var).k().setVisibility(0);
            g1.J3(g1Var).h().setVisibility(8);
            g1Var.K3();
            wVar.f419655d.invoke();
        }
        x25.l0 l0Var3 = l0Var;
        x25.u uVar3 = (x25.u) l0Var3.a(x25.u.class);
        if (uVar3 != null) {
            if (!wk5.n0.K(uVar3.f419646c)) {
                g1.J3(g1Var).k().setVisibility(8);
                g1.J3(g1Var).h().setVisibility(0);
            } else {
                g1.J3(g1Var).k().setVisibility(0);
                g1.J3(g1Var).h().setVisibility(8);
                g1Var.K3();
                uVar3.f419647d.invoke();
            }
        }
        ft4.d dVar = l0Var3.f233567d;
        if (dVar != null && (dVar instanceof x25.v)) {
            x25.v vVar = (x25.v) dVar;
            t25.c cVar = vVar.f419650b.f351532h;
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.ui.mvvm.item.extension.addressbook.SelectContactAddressBookListItemExtension");
            u25.d dVar2 = (u25.d) cVar;
            HashMap map2 = l0Var3.f419617v;
            if (map2 != null && (obj2 = map2.get(Integer.valueOf(dVar2.f369209c))) != null) {
                fs2.u uVar4 = obj2 instanceof fs2.u ? (fs2.u) obj2 : null;
                if (uVar4 != null) {
                    s25.j jVar = vVar.f419650b;
                    boolean z18 = jVar.f351546y;
                    MvvmList mvvmList = vVar.f419651c;
                    if (z18) {
                        List list = uVar4.f233130e;
                        List listSubList = list.subList(3, list.size());
                        ArrayList arrayList4 = new ArrayList();
                        int i26 = 0;
                        for (Object obj4 : listSubList) {
                            int i27 = i26 + 1;
                            if (i26 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            fs2.w wVar2 = (fs2.w) obj4;
                            d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(wVar2.f233145e, true);
                            u25.d dVar3 = new u25.d(wVar2, uVar4.f233129d, dVar2.f369209c, i26 + 3, 0, 0, null, true, 112, null);
                            s25.h hVar = s25.j.G;
                            int i28 = s25.j.S;
                            String strH1 = d3VarN.h1();
                            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                            arrayList4.add(u25.d.f369206i.a(g1Var.getActivity(), hVar.a(strH1, i28, dVar3.f369209c), d3VarN, i28, dVar3));
                            i26 = i27;
                        }
                        if (mvvmList != null) {
                            MvvmList.o(mvvmList, arrayList4, false, 2, null);
                        }
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        List list2 = uVar4.f233130e;
                        for (fs2.w wVar3 : list2.subList(3, list2.size())) {
                            s25.h hVar2 = s25.j.G;
                            String auxIndex = wVar3.f233145e;
                            kotlin.jvm.internal.o.f(auxIndex, "auxIndex");
                            arrayList5.add(hVar2.a(auxIndex, s25.j.S, dVar2.f369209c));
                        }
                        if (mvvmList != null) {
                            mvvmList.s(arrayList5);
                        }
                    }
                    s25.j jVar2 = (s25.j) jVar.F0();
                    jVar2.f351546y = !jVar2.f351546y;
                    if (mvvmList != null) {
                        MvvmList.z(mvvmList, jVar2, false, 2, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
