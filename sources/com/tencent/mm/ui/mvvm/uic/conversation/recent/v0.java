package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f196198d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(d1 d1Var) {
        super(1);
        this.f196198d = d1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d1 d1Var;
        Object obj2;
        d1 d1Var2;
        zk5.u uVar;
        Object[] objArr;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.w wVar = (x25.w) state.a(x25.w.class);
        d1 d1Var3 = this.f196198d;
        if (wVar == null) {
            d1Var = d1Var3;
        } else if (!wk5.n0.K(wVar.f419654c)) {
            ft4.e eVar = wVar.f233568a;
            if (eVar == null || !(eVar instanceof x25.x)) {
                d1Var2 = d1Var3;
            } else {
                x25.x xVar = (x25.x) eVar;
                d1Var3.getClass();
                StringBuilder sb6 = new StringBuilder("startSearch ");
                String str = xVar.f419658b;
                sb6.append(str);
                m2.j("MicroMsg.RecentConversationSearchUIC", sb6.toString(), null);
                AppCompatActivity activity = d1Var3.getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                MMActivity mMActivity = (MMActivity) activity;
                if (!state.e()) {
                    mMActivity.showOptionMenu(false);
                }
                ArrayList arrayList = d1Var3.f196141e;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
                }
                arrayList.clear();
                HashMap map = new HashMap();
                h2 h2VarB = q2.b(0, 0, null, 7, null);
                ArrayList arrayList2 = new ArrayList();
                h2 h2VarB2 = q2.b(0, 0, null, 7, null);
                fs2.t tVar = new fs2.t();
                tVar.f233111c = str;
                tVar.f233120l = hs2.b.f264699d;
                tVar.f233110b = 16;
                oh5.g gVar = d1Var3.f196140d;
                tVar.f233122n = (q3) ((oh5.n) gVar).getValue();
                tVar.f233115g = new int[]{131072, 131081};
                d1Var2 = d1Var3;
                tVar.f233121m = new t0(d1Var3, xVar, h2VarB2, 0, false, 12, null);
                HashSet hashSet = tVar.f233118j;
                HashSet hashSet2 = state.f419611p;
                hashSet.addAll(hashSet2);
                tVar.f233124p = true;
                fs2.c cVarOb = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
                arrayList.add(cVarOb);
                LifecycleScope lifecycleScopeB3 = d1Var2.B3();
                if (lifecycleScopeB3 != null) {
                    uVar = null;
                    us4.i.d(lifecycleScopeB3, null, new x0(h2VarB2, arrayList2, d1Var2, map, h2VarB, null), 1, null);
                } else {
                    uVar = null;
                }
                h2 h2VarB3 = q2.b(0, 0, uVar, 7, uVar);
                fs2.t tVar2 = new fs2.t();
                tVar2.f233111c = str;
                tVar2.f233120l = hs2.a.f264698d;
                tVar2.f233110b = 32;
                tVar2.f233122n = (q3) ((oh5.n) gVar).getValue();
                tVar2.f233121m = new t0(d1Var2, xVar, h2VarB3, 0, false, 12, null);
                tVar2.f233118j.addAll(hashSet2);
                tVar2.f233124p = true;
                fs2.c cVarOb2 = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar2);
                arrayList.add(cVarOb2);
                LifecycleScope lifecycleScopeB32 = d1Var2.B3();
                if (lifecycleScopeB32 != null) {
                    us4.i.d(lifecycleScopeB32, null, new z0(h2VarB3, arrayList2, d1Var2, map, h2VarB, null), 1, null);
                }
                LifecycleScope lifecycleScopeB33 = d1Var2.B3();
                if (lifecycleScopeB33 != null) {
                    objArr = null;
                    us4.i.d(lifecycleScopeB33, null, new b1(h2VarB, d1Var2, xVar, map, null), 1, null);
                } else {
                    objArr = null;
                }
                m2.j("MicroMsg.RecentConversationSearchUIC", "startSearch " + cVarOb2.hashCode() + ' ' + cVarOb.hashCode(), objArr);
            }
            d1.J3(d1Var2).k().setVisibility(8);
            d1.J3(d1Var2).h().setVisibility(0);
            d1Var = d1Var2;
        } else {
            d1.J3(d1Var3).k().setVisibility(0);
            d1.J3(d1Var3).h().setVisibility(8);
            d1Var = d1Var3;
            d1Var.K3(state);
            wVar.f419655d.invoke();
        }
        x25.u uVar2 = (x25.u) state.a(x25.u.class);
        if (uVar2 != null) {
            if (!wk5.n0.K(uVar2.f419646c)) {
                d1.J3(d1Var).k().setVisibility(8);
                d1.J3(d1Var).h().setVisibility(0);
            } else {
                d1.J3(d1Var).k().setVisibility(0);
                d1.J3(d1Var).h().setVisibility(8);
                d1Var.K3(state);
                uVar2.f419647d.invoke();
            }
        }
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.v)) {
            x25.v vVar = (x25.v) dVar;
            t25.c cVar = vVar.f419650b.f351532h;
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.ui.mvvm.item.extension.conversation.RecentConversationListItemExtension");
            w25.e eVar2 = (w25.e) cVar;
            HashMap map2 = state.f419617v;
            if (map2 != null && (obj2 = map2.get(Integer.valueOf(eVar2.f388681e))) != null) {
                fs2.u uVar3 = obj2 instanceof fs2.u ? (fs2.u) obj2 : null;
                if (uVar3 != null) {
                    s25.j jVar = vVar.f419650b;
                    boolean z16 = jVar.f351546y;
                    MvvmList mvvmList = vVar.f419651c;
                    if (z16) {
                        List list = uVar3.f233130e;
                        List listSubList = list.subList(3, list.size());
                        ArrayList arrayList3 = new ArrayList();
                        int i16 = 0;
                        for (Object obj3 : listSubList) {
                            int i17 = i16 + 1;
                            if (i16 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            fs2.w wVar2 = (fs2.w) obj3;
                            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(wVar2.f233145e, true);
                            w25.e eVar3 = new w25.e(0L, 0L, wVar2, uVar3.f233129d, eVar2.f388681e, i16 + 3, false, 67, null);
                            s25.h hVar = s25.j.G;
                            int i18 = s25.j.S;
                            String strH1 = d3VarN.h1();
                            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                            arrayList3.add(w25.e.f388676h.a(d1Var.getActivity(), hVar.a(strH1, i18, eVar3.f388681e), d3VarN, i18, eVar3, (32 & 32) != 0 ? i18 : 0));
                            i16 = i17;
                        }
                        if (mvvmList != null) {
                            mvvmList.m(arrayList3, false);
                        }
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        List list2 = uVar3.f233130e;
                        for (fs2.w wVar3 : list2.subList(3, list2.size())) {
                            s25.h hVar2 = s25.j.G;
                            String auxIndex = wVar3.f233145e;
                            kotlin.jvm.internal.o.f(auxIndex, "auxIndex");
                            arrayList4.add(hVar2.a(auxIndex, s25.j.S, eVar2.f388681e));
                        }
                        if (mvvmList != null) {
                            mvvmList.s(arrayList4);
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
